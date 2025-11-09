package com.voltyaan.RideService.Service.Impl;

import com.voltyaan.RideService.EventsDTOs.RideEvent;
import com.voltyaan.RideService.KafkaEvents.RideEventProducer;
import com.voltyaan.RideService.Service.RideService;
import com.voltyaan.RideService.constants.RideStatus;
import com.voltyaan.RideService.entity.Ride;
import com.voltyaan.RideService.repository.RideRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RideServiceImpl implements RideService {

    private final RideRepository rideRepository;
    private final RideEventProducer rideEventProducer;

    public Ride requestRide(Ride rideRequest) {
        rideRequest.setStatus(RideStatus.REQUESTED);
        rideRequest.setCreatedAt(LocalDateTime.now());
        Ride savedRide= rideRepository.save(rideRequest);

        //produce event
        RideEvent rideEvent= RideEvent.builder()
                .rideId(savedRide.getId())
                .passengerId(savedRide.getPassengerId())
                .status(savedRide.getStatus())
                .createdAt(savedRide.getCreatedAt())
                .dropoffLocation(savedRide.getDropoffLocation())
                .pickupLocation(savedRide.getPickupLocation())
                .build();
        rideEventProducer.sendRideEvent(rideEvent);
        return savedRide;
    }

    public Optional<Ride> getRideById(Long rideId) {
        return rideRepository.findById(rideId);
    }

    public Ride updateRideStatus(Long rideId, RideStatus status) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));
        ride.setStatus(status);
        if (status == RideStatus.COMPLETED) {
            ride.setCompletedAt(LocalDateTime.now());
        }
        return rideRepository.save(ride);
    }
}
