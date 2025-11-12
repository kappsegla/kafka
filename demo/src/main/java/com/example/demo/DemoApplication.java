package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }


    @EventListener
    @Async
    public void handleAsyncEvent(CustomEvent event) {
        System.out.println("Received spring custom event - " + event.getMessage() + " - " + Thread.currentThread().getName());

    }
}
