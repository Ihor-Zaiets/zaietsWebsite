package com.ihorzaiets.email_event_producer.module.EmailEventProducer;

import com.ihorzaiets.email_event_producer.entity.EmailEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmailEventProducerService {

    @Autowired
    private KafkaTemplate<String, EmailEvent> kafkaTemplate;

    public void createEmailEvent(EmailEvent emailEvent) {
        kafkaTemplate.send("email", emailEvent);
    }
}
