package com.voltyaan.RideService.Service;

import com.voltyaan.RideService.constants.RideStatus;
import com.voltyaan.RideService.entity.Ride;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface RideService {
    Ride requestRide(Ride rideRequest);
    Optional<Ride> getRideById(Long rideId);
    Ride updateRideStatus(Long rideId, RideStatus status);
}
