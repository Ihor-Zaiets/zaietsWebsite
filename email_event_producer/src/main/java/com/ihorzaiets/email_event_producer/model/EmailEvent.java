package com.ihorzaiets.email_event_producer.model;

public record EmailEvent(String from, String subject, String body) {}
