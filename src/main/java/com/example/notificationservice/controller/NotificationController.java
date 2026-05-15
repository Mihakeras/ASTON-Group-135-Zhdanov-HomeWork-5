package com.example.notificationservice.controller;

import com.example.notificationservice.dto.EmailRequestDto;
import com.example.notificationservice.dto.EmailResponseDto;
import com.example.notificationservice.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/email")
    public EmailResponseDto sendEmail(@RequestBody EmailRequestDto request) {
        if ("create".equalsIgnoreCase(request.getType())) {
            emailService.sendAccountCreationEmail(request.getEmail());
        } else if ("delete".equalsIgnoreCase(request.getType())) {
            emailService.sendAccountDeletionEmail(request.getEmail());
        } else {
            throw new IllegalArgumentException("Invalid type. Use 'create' or 'delete'");
        }
        return new EmailResponseDto("Email sent to " + request.getEmail());
    }
}