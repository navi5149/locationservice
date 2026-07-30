package com.alpha.locationservice.dto;

import java.util.ArrayList;

public class FairEstimationResponseDto {

	private String pickupAddress;
	private String dropAddress;
	private double distance;
	private int estimatedTime;
	private ArrayList<VehicleOptionDto> vehicleOptions;

	public FairEstimationResponseDto(String pickupAddress, String dropAddress, double distance, int estimatedTime,
			ArrayList<VehicleOptionDto> vehicleOptions) {
		super();
		this.pickupAddress = pickupAddress;
		this.dropAddress = dropAddress;
		this.distance = distance;
		this.estimatedTime = estimatedTime;
		this.vehicleOptions = vehicleOptions;
	}

	public FairEstimationResponseDto() {
		super();
	}

	public String getPickupAddress() {
		return pickupAddress;
	}

	public void setPickupAddress(String pickupAddress) {
		this.pickupAddress = pickupAddress;
	}

	public String getDropAddress() {
		return dropAddress;
	}

	public void setDropAddress(String dropAddress) {
		this.dropAddress = dropAddress;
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

	public ArrayList<VehicleOptionDto> getVehicleOptions() {
		return vehicleOptions;
	}

	public void setVehicleOptions(ArrayList<VehicleOptionDto> vehicleOptions) {
		this.vehicleOptions = vehicleOptions;
	}

}
