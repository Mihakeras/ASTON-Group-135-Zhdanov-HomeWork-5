package com.example.notificationservice.dto;

public class EmailResponseDto {
    private String message;

    public EmailResponseDto(String message) { this.message = message; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}