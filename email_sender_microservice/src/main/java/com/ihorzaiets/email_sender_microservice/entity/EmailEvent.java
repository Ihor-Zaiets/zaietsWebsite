package com.ihorzaiets.email_sender_microservice.entity;

public record EmailEvent(String from, String subject, String body) {}
