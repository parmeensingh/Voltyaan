package com.voltyaan.RideService.DTO.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RideRequest {
    private Long passengerId;
    private String pickupLocation;
    private String dropLocation;
}
