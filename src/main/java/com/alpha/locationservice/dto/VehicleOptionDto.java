package com.alpha.locationservice.dto;

public class VehicleOptionDto {

	private String vehicleType;
	private double baseFare;
	private double perKmCharge;
	private double estimatedFare;

	public VehicleOptionDto(String vehicleType, double baseFare, double perKmCharge, double estimatedFare) {
		super();
		this.vehicleType = vehicleType;
		this.baseFare = baseFare;
		this.perKmCharge = perKmCharge;
		this.estimatedFare = estimatedFare;
	}

	public VehicleOptionDto() {
		super();
	}

	public String getVehicleType() {
		return vehicleType;
	}

	public void setVehicleType(String vehicleType) {
		this.vehicleType = vehicleType;
	}

	public double getBaseFare() {
		return baseFare;
	}

	public void setBaseFare(double baseFare) {
		this.baseFare = baseFare;
	}

	public double getPerKmCharge() {
		return perKmCharge;
	}

	public void setPerKmCharge(double perKmCharge) {
		this.perKmCharge = perKmCharge;
	}

	public double getEstimatedFare() {
		return estimatedFare;
	}

	public void setEstimatedFare(double estimatedFare) {
		this.estimatedFare = estimatedFare;
	}

}
