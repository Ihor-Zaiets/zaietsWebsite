package com.ihorzaiets.email_sender_microservice.service;

import com.ihorzaiets.email_sender_microservice.entity.EmailEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class KafkaEmailConsumerService {

    @Value(value="${secret.application.email.login}")
    private String applicationEmail;

    @Autowired
    private JavaMailSender javaMailSender;

    @KafkaListener(topics = "email", groupId = "emails")
    public void consumeEmail(EmailEvent emailEvent) {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(applicationEmail);
        mailMessage.setSubject(emailEvent.subject());
        mailMessage.setText("Message from: " + emailEvent.email() + "\n\n" + emailEvent.body());
        javaMailSender.send(mailMessage);
        System.out.println(emailEvent);
    }
}
