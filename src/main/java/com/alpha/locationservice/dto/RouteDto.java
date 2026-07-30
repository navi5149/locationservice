package com.alpha.locationservice.dto;

public class RouteDto {

	private double distance;
	private int estimatedTime;

	public RouteDto() {
	}

	public RouteDto(double distance, int estimatedTime) {
		this.distance = distance;
		this.estimatedTime = estimatedTime;
	}

	public double getDistance() {
		return distance;
	}

	public void setDistance(double distance) {
		this.distance = distance;
	}

	public int getEstimatedTime() {
		return estimatedTime;
	}

	public void setEstimatedTime(int estimatedTime) {
		this.estimatedTime = estimatedTime;
	}
}
