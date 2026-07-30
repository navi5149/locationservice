package com.alpha.locationservice.service;

import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alpha.locationservice.dto.DirectionsResponseDto;
import com.alpha.locationservice.dto.DirectionsRouteDto;
import com.alpha.locationservice.dto.FairEstimationResponseDto;
import com.alpha.locationservice.dto.FareRequestDto;
import com.alpha.locationservice.dto.LocationResponseDto;
import com.alpha.locationservice.dto.ResponseStructure;
import com.alpha.locationservice.dto.RouteDto;
import com.alpha.locationservice.dto.VehicleOptionDto;
import com.alpha.locationservice.exception.ExternalApiException;
import com.alpha.locationservice.exception.InvalidLocationException;
import com.alpha.locationservice.exception.LocationNotFoundException;

@Service
public class LocationService {

	private final String skey = "pk.926d99f304ad97f7779fa64fdb0976e6";

	@Autowired
	private RestTemplate resttemplate;

	public ResponseStructure<ArrayList<LocationResponseDto>> findDestinationLocation(String skey) {

		if (skey == null || skey.trim().isEmpty()) {
			throw new InvalidLocationException("PLEASE ENTER A VALID LOCATION");
		}

		String url = "https://api.locationiq.com/v1/autocomplete?key=pk.926d99f304ad97f7779fa64fdb0976e6&q=" + skey
				+ "&limit=5&dedupe=1&";

		ArrayList<Map<String, Object>> response;
		try {
			response = resttemplate.getForObject(url, ArrayList.class);

		} catch (Exception e) {
			throw new ExternalApiException("LOCATION SERVICE IS CURRENTLY UNAVAILABLE");
		}

		ArrayList<LocationResponseDto> locations = new ArrayList<>();

		for (Map<String, Object> object : response) {

			LocationResponseDto location = new LocationResponseDto();

			Map<String, Object> address = (Map<String, Object>) object.get("address");

			location.setName((String) address.get("name"));
			location.setDisplayName((String) object.get("display_name"));
			location.setLatitude(Double.parseDouble((String) object.get("lat")));
			location.setLongitude(Double.parseDouble((String) object.get("lon")));
			location.setCity((String) address.get("city"));
			location.setState((String) address.get("state"));
			location.setCountry((String) address.get("country"));
			location.setPincode((String) address.get("postcode"));

			locations.add(location);
		}

		ResponseStructure<ArrayList<LocationResponseDto>> rs = new ResponseStructure<>();

		if (locations.isEmpty()) {

			throw new LocationNotFoundException("LOCATIONS NOT FOUND");
		}
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("LOCATIONS FOUND");
		rs.setData(locations);

		return rs;
	}

	private String getAddress(double latitude, double longitude) {

		String url = "https://us1.locationiq.com/v1/reverse?key=" + skey + "&lat=" + latitude + "&lon=" + longitude
				+ "&format=json";
		try {

			Map<String, Object> response = resttemplate.getForObject(url, Map.class);

			return (String) response.get("display_name");

		} catch (Exception e) {

			throw new ExternalApiException("Unable to fetch address.");
		}

	}

	private RouteDto getRouteDetails(double pickupLat, double pickupLon, double dropLat, double dropLon) {

		String url = "https://us1.locationiq.com/v1/directions/driving/" + pickupLon + "," + pickupLat + ";" + dropLon
				+ "," + dropLat + "?key=" + skey + "&overview=false" + "&steps=false";

		DirectionsResponseDto response;

		try {
			response = resttemplate.getForObject(url, DirectionsResponseDto.class);

		} catch (Exception e) {
			throw new ExternalApiException("Unable to fetch route details.");
		}
		if (response.getRoutes() == null || response.getRoutes().isEmpty()) {

			throw new LocationNotFoundException("Route not found.");
		}

		DirectionsRouteDto routeResponse = response.getRoutes().get(0);

		return new RouteDto(routeResponse.getDistance() / 1000, (int) (routeResponse.getDuration() / 60));
	}

	public ResponseStructure<FairEstimationResponseDto> estimateFare(FareRequestDto request) {

		String pickupAddress = getAddress(request.getPickupLatitude(), request.getPickupLongitude());

		String dropAddress = getAddress(request.getDropLatitude(), request.getDropLongitude());

		RouteDto route = getRouteDetails(request.getPickupLatitude(), request.getPickupLongitude(),
				request.getDropLatitude(), request.getDropLongitude());

		double distance = route.getDistance();
		int time = route.getEstimatedTime();

		ArrayList<VehicleOptionDto> vehicles = new ArrayList<>();

		vehicles.add(new VehicleOptionDto("BIKE", 25, 8, 25 + distance * 8));

		vehicles.add(new VehicleOptionDto("AUTO", 40, 15, 40 + distance * 15));

		vehicles.add(new VehicleOptionDto("CAB", 80, 20, 80 + distance * 20));

		FairEstimationResponseDto fare = new FairEstimationResponseDto(pickupAddress, dropAddress, distance, time,
				vehicles);

		ResponseStructure<FairEstimationResponseDto> response = new ResponseStructure<>();

		response.setStatuscode(HttpStatus.OK.value());
		response.setMessage("Fare estimated successfully.");
		response.setData(fare);
		System.out.println(response);

		return response;
	}
}
