package com.example.userservice.service;

import com.example.userservice.dto.UserEventDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventPublisherService {

    private static final String TOPIC = "user-events";

    @Autowired
    private KafkaTemplate<String, UserEventDto> kafkaTemplate;

    public void sendUserEvent(String operation, String email) {
        UserEventDto event = new UserEventDto(operation, email);
        kafkaTemplate.send(TOPIC, email, event);
        System.out.println("Sent event: " + operation + " for " + email);
    }
}