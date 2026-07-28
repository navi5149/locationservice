package com.alpha.locationservice.dto;

public class LocationResponseDto {
	
	
	    private String lat;
	    private String lon;
	    private AddressDto address;

	    public LocationResponseDto() {
	    }

	    public String getLat() {
	        return lat;
	    }

	    public void setLat(String lat) {
	        this.lat = lat;
	    }

	    public String getLon() {
	        return lon;
	    }

	    public void setLon(String lon) {
	        this.lon = lon;
	    }

	    public AddressDto getAddress() {
	        return address;
	    }

	    public void setAddress(AddressDto address) {
	        this.address = address;
	    }
	}


