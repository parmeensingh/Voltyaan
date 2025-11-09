package com.voltyaan.DriverService.EventDTOs;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.voltyaan.DriverService.DriverConstants.RideStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideEvent {
    private Long rideId;
    private Long passengerId;
    private Long driverId;
    private String pickupLocation;
    private String dropoffLocation;
    private Double fare;
    private RideStatus status;
    @JsonIgnore
    private LocalDateTime createdAt;
    @JsonIgnore
    private LocalDateTime completedAt;

}
