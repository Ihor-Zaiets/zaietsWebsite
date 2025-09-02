package com.ihorzaiets.email_event_producer.entity;

public record EmailEvent(String from, String subject, String body) {}
