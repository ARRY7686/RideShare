package com.aadi.uber.dto;

public class AcceptRideResponse {

    private String rideId;
    private String status;

    public AcceptRideResponse(String rideId, String status) {
        this.rideId = rideId;
        this.status = status;
    }

    public String getRideId() {
        return rideId;
    }

    public String getStatus() {
        return status;
    }
}
