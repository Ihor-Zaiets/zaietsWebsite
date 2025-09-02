package com.ihorzaiets.email_event_producer.module.EmailEventProducer;

import com.ihorzaiets.email_event_producer.entity.EmailEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/emailEvent")
public class EmailEventProducerController {

    @Autowired
    private EmailEventProducerService emailEventProducerService;

    @PostMapping("/create")
    public ResponseEntity<Void> createEmailEvent(@RequestBody EmailEvent emailEvent) {
        emailEventProducerService.createEmailEvent(emailEvent);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
