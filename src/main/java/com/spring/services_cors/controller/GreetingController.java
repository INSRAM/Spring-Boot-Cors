package com.spring.services_cors.controller;

import com.spring.services_cors.dto.Greetings;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.concurrent.atomic.AtomicLong;

public class GreetingController {

    private static final String template = "Hello, %s!";

    private final AtomicLong counter = new AtomicLong();


    @CrossOrigin(origins = "http://localhost:9000")
    @GetMapping("/greeting")
    public Greetings greetings(@RequestParam(required = false, defaultValue = "World") String name){
        System.out.println("========= get greetings ==========");
        return new Greetings(counter.incrementAndGet(), String.format(template,name));
    }

    @GetMapping("/greeting-javaconfig")
    public Greetings greetingsWithJavaConfig(@RequestParam(required = false, defaultValue = "World") String name){
        System.out.println("========= get greetings ==========");
        return new Greetings(counter.incrementAndGet(), String.format(template,name));
    }

}
