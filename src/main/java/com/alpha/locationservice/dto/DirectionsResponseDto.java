package com.alpha.locationservice.dto;

import java.util.List;

public class DirectionsResponseDto {

	private String code;
	private List<DirectionsRouteDto> routes;

	public DirectionsResponseDto() {
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public List<DirectionsRouteDto> getRoutes() {
		return routes;
	}

	public void setRoutes(List<DirectionsRouteDto> routes) {
		this.routes = routes;
	}

}
