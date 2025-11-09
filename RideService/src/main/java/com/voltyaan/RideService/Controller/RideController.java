package com.voltyaan.RideService.Controller;

import com.voltyaan.RideService.Service.RideService;
import com.voltyaan.RideService.constants.RideStatus;
import com.voltyaan.RideService.entity.Ride;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping("/request")
    public Ride requestRide(@RequestBody Ride rideRequest) {
        return rideService.requestRide(rideRequest);
    }

    @GetMapping("/{rideId}")
    public Optional<Ride> getRide(@PathVariable Long rideId) {
        return rideService.getRideById(rideId);
    }

    @PutMapping("/{rideId}/status")
    public Ride updateRideStatus(@PathVariable Long rideId, @RequestParam RideStatus status) {
        return rideService.updateRideStatus(rideId, status);
    }
}
