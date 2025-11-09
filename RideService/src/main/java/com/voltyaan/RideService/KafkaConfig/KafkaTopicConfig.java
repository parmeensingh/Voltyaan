package com.voltyaan.RideService.KafkaConfig;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Value("${spring.kafka.topics.ride-events.partitions}")
    private int partitions;

    @Value("${spring.kafka.topics.ride-events.replicas}")
    private short replicas;

    @Bean
    public NewTopic rideEventTopics(){
        return TopicBuilder.name("ride-events")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
