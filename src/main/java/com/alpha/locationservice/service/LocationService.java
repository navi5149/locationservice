package com.alpha.locationservice.service;

import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.alpha.locationservice.dto.AddressDto;
import com.alpha.locationservice.dto.LocationResponseDto;
import com.alpha.locationservice.dto.ResponseStructure;

@Service
public class LocationService {

	@Autowired
	private RestTemplate resttemplate;
	
	public ResponseStructure<ArrayList<LocationResponseDto>> findDestinationLocation(String skey) {
		
		String url="https://api.locationiq.com/v1/autocomplete?key=pk.926d99f304ad97f7779fa64fdb0976e6&q="+skey+"&limit=5&dedupe=1&";
		
		
		ArrayList<Map<String, Object>> response=resttemplate.getForObject(url,ArrayList.class);
		
		ResponseStructure<ArrayList<LocationResponseDto>> rs =
		        new ResponseStructure<>();
		ArrayList<LocationResponseDto> locations = new ArrayList<>();
		
		
		for (Map<String, Object>  object: response) {
			
			LocationResponseDto location = new LocationResponseDto();
			
			location.setLat((String) object.get("lat"));
		    location.setLon((String) object.get("lon"));
			
			Map<String, Object> addressmap=(Map<String, Object>) object.get("address");
			
			AddressDto address = new AddressDto();

		    address.setName((String) addressmap.get("name"));
		    address.setRoad((String) addressmap.get("road"));
		    address.setNeighbourhood((String) addressmap.get("neighbourhood"));
		    address.setSuburb((String) addressmap.get("suburb"));
		    address.setCity((String) addressmap.get("city"));
		    address.setCounty((String) addressmap.get("county"));
		    address.setState((String) addressmap.get("state"));
		    address.setPostcode((String) addressmap.get("postcode"));
		    address.setCountry((String) addressmap.get("country"));
		    address.setCountry_code((String) addressmap.get("country_code"));
		    
		    location.setAddress(address);

		    locations.add(location);
		}
			
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("LOCATIONS FOUND");
		rs.setData(locations);

		return rs;
		
		
	}

}
