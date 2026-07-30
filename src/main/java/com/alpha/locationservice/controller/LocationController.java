package com.alpha.locationservice.controller;

import java.util.ArrayList;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.locationservice.dto.FairEstimationResponseDto;
import com.alpha.locationservice.dto.FareRequestDto;
import com.alpha.locationservice.dto.LocationResponseDto;
import com.alpha.locationservice.dto.ResponseStructure;
import com.alpha.locationservice.service.LocationService;

@RestController
public class LocationController {

	@Autowired
	private LocationService locservice;

	@GetMapping("/location/finddestinationlocation")
	public ResponseStructure<ArrayList<LocationResponseDto>> findDestinationLocation(@RequestParam String skey) {
		return locservice.findDestinationLocation(skey);
	}

	@PostMapping("/location/fairestimation")
	public ResponseStructure<FairEstimationResponseDto> estimateFare(@RequestBody FareRequestDto request) {
		return locservice.estimateFare(request);
	}

}
