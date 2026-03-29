package com.helloworld.hellloworld.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String sayHello() {
        return "PR Insight Engine is Live!";
    }

    @GetMapping("/test")
    public String test() {
        // Intentional messy code for AI to find
        String msg = "Testing the AI";
        return msg;
    }
    // Add this somewhere in your project
    public void testMethod(String input) {
        if(input == "test") { // Bad practice: using == for String comparison
            System.out.println("Match");
        }
    }
}

