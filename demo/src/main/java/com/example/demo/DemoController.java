package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    final CustomSpringEventPublisher publisher;

    public DemoController(CustomSpringEventPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping("/event")
    public ResponseEntity<String> createEvent(){
        publisher.publishCustomEvent("Hello World " +  Thread.currentThread().getName());
        return ResponseEntity.ok("Event published");
    }
}
