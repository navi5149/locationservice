package com.alpha.locationservice.exception;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.locationservice.dto.LocationResponseDto;
import com.alpha.locationservice.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(LocationNotFoundException.class)
	public ResponseStructure<ArrayList<LocationResponseDto>> handleLocationNotFound(LocationNotFoundException ex) {
		ResponseStructure<ArrayList<LocationResponseDto>> rs = new ResponseStructure<>();

		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage(ex.getMessage());
		rs.setData(new ArrayList<>());

		return rs;
	}

	@ExceptionHandler(InvalidLocationException.class)
	public ResponseStructure<ArrayList<LocationResponseDto>> handleInvalidLocation(InvalidLocationException ex) {
		ResponseStructure<ArrayList<LocationResponseDto>> rs = new ResponseStructure<>();

		rs.setStatuscode(HttpStatus.BAD_REQUEST.value());
		rs.setMessage(ex.getMessage());
		rs.setData(new ArrayList<>());

		return rs;
	}

	@ExceptionHandler(ExternalApiException.class)
	public ResponseStructure<ArrayList<LocationResponseDto>> handleExternalApi(ExternalApiException ex) {

		ResponseStructure<ArrayList<LocationResponseDto>> rs = new ResponseStructure<>();

		rs.setStatuscode(HttpStatus.SERVICE_UNAVAILABLE.value());
		rs.setMessage(ex.getMessage());
		rs.setData(new ArrayList<>());

		return rs;
	}

}
