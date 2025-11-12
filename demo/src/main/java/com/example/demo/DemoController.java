package com.example.demo;

import com.example.common.User;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    KafkaTemplate<String, User> template;

    public DemoController(KafkaTemplate<String, User> template) {
        this.template = template;
    }

    @PostMapping("/event")
    public ResponseEntity<String> createEvent(@RequestParam String key) {
        var user = new User("Test", true);
        var cf = template.send("mytopic", key, user);
        cf.join();
        return ResponseEntity.ok("");
    }
}
