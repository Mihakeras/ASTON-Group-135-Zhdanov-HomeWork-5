package com.example.notificationservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendAccountCreationEmail(String to) {
        sendEmail(to, "Добро пожаловать!",
                "Здравствуйте! Ваш аккаунт на сайте был успешно создан.");
    }

    public void sendAccountDeletionEmail(String to) {
        sendEmail(to, "Аккаунт удалён",
                "Здравствуйте! Ваш аккаунт был удалён.");
    }

    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
        System.out.println("Email sent to " + to);
    }
}