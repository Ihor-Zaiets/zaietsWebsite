package com.ihorzaiets.email_sender_microservice.model;

public record EmailEvent(String from, String subject, String body) {}
