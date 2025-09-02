package com.ihorzaiets.email_sender_microservice.entity;

public record EmailEvent(String email, String subject, String body) {}
