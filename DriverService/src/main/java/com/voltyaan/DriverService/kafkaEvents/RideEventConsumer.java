package com.voltyaan.DriverService.kafkaEvents;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.voltyaan.DriverService.EventDTOs.RideEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static com.voltyaan.DriverService.DriverConstants.RideStatus.*;

@Service
@Slf4j
public class RideEventConsumer {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "ride-events", groupId = "driver-service-group")
    public void consumeRideEvent(String message) {
        try {
            RideEvent rideEvent = objectMapper.readValue(message, RideEvent.class);
            log.info("✅ Received ride event: {}", rideEvent);
            System.out.println("Received ride event: " + rideEvent);

            switch (rideEvent.getStatus()) {
                case REQUESTED ->
                        log.info("New ride requested with ID: {}", rideEvent.getRideId());
                case ACCEPTED ->
                        log.info("Ride accepted with ID: {}", rideEvent.getRideId());
                case COMPLETED ->
                        log.info("Ride completed with ID: {}", rideEvent.getRideId());
                default ->
                        log.warn("Unknown ride status: {}", rideEvent.getStatus());
            }

        } catch (Exception e) {
            log.error("❌ Failed to process ride event: {}", e.getMessage(), e);
        }
    }
}
