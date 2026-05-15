package com.example.notificationservice.service;

import com.example.userservice.dto.UserEventDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private EmailService emailService;

    @KafkaListener(topics = "user-events", groupId = "notification-group")
    public void listen(UserEventDto event) {
        System.out.println("Received event: " + event.getOperation() + " for " + event.getEmail());

        if ("CREATE".equalsIgnoreCase(event.getOperation())) {
            emailService.sendAccountCreationEmail(event.getEmail());
        } else if ("DELETE".equalsIgnoreCase(event.getOperation())) {
            emailService.sendAccountDeletionEmail(event.getEmail());
        } else {
            System.out.println("Unknown operation: " + event.getOperation());
        }
    }
}