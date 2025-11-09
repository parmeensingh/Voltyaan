package com.voltyaan.RideService.EventsDTOs;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.voltyaan.RideService.constants.RideStatus;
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
    //did it to make it work with Kafka serialization
    @JsonIgnore
    private LocalDateTime createdAt;
    @JsonIgnore
    private LocalDateTime completedAt;

}
