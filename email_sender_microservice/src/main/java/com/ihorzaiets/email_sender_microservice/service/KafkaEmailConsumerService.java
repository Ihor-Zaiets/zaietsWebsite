package com.ihorzaiets.email_sender_microservice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class KafkaEmailConsumerService {

    @Autowired
    private JavaMailSender javaMailSender;

    @KafkaListener(topics = "email", groupId = "emails")
    public void consumeEmail(String message) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("zaiets8202@gmail.com");
        mailMessage.setTo("ihor.zaiets.developer@gmail.com");
        mailMessage.setSubject("Email");
        mailMessage.setText(message);
        javaMailSender.send(mailMessage);
        System.out.println(message);
    }
}
