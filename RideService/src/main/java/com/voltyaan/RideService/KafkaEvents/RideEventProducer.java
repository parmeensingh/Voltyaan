package com.voltyaan.RideService.KafkaEvents;

import com.voltyaan.RideService.EventsDTOs.RideEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class RideEventProducer {

    private final KafkaTemplate  <String,Object> kafkaTemplate;

    public void sendRideEvent(RideEvent rideEvent){
        kafkaTemplate.send("ride-events", String.valueOf(rideEvent.getRideId()),rideEvent);
    }
}
