package com.alpha.locationservice.dto;

public class FareRequestDto {

	private double pickupLatitude;
	private double pickupLongitude;

	private double dropLatitude;
	private double dropLongitude;

	public FareRequestDto(double pickupLatitude, double pickupLongitude, double dropLatitude, double dropLongitude) {
		super();
		this.pickupLatitude = pickupLatitude;
		this.pickupLongitude = pickupLongitude;
		this.dropLatitude = dropLatitude;
		this.dropLongitude = dropLongitude;
	}

	public FareRequestDto() {
		super();
	}

	public double getPickupLatitude() {
		return pickupLatitude;
	}

	public void setPickupLatitude(double pickupLatitude) {
		this.pickupLatitude = pickupLatitude;
	}

	public double getPickupLongitude() {
		return pickupLongitude;
	}

	public void setPickupLongitude(double pickupLongitude) {
		this.pickupLongitude = pickupLongitude;
	}

	public double getDropLatitude() {
		return dropLatitude;
	}

	public void setDropLatitude(double dropLatitude) {
		this.dropLatitude = dropLatitude;
	}

	public double getDropLongitude() {
		return dropLongitude;
	}

	public void setDropLongitude(double dropLongitude) {
		this.dropLongitude = dropLongitude;
	}

}
