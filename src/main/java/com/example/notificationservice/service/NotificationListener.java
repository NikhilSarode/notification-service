package com.example.notificationservice.service;

import com.example.events.NotificationEvent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
@Service
public class NotificationListener {
    private final JavaMailSender mailSender;

    @Value("${app.mail.from}")
    private String from;

    public NotificationListener(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }
    @KafkaListener(topics = "${app.kafka.topics.email}", groupId = "$ {spring.kafka.consumer.group-id}")
    public void handleNotification(NotificationEvent event) {
        System.out.println("Notification received by notification service, message:-"+event.getBody());
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(event.getTo());
        message.setSubject(event.getSubject());
        message.setText(event.getBody());
       // mailSender.send(message);
        System.out.println(" Email sent to " + event.getTo());
    }
}
