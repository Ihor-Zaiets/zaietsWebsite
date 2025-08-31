package com.ihorzaiets.notification_microservice.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaNotificationConsumerService {

    @KafkaListener(topics = "notification", groupId = "notifications")
    public void consumeNotification(String message) {
        System.out.println(message);
    }
}
