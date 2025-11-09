package com.voltyaan.RideService.DTO.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RideResponse {
    private Long rideId;
    private String status;
    private Double estimatedFare;
    private String driverAssigned;
}
