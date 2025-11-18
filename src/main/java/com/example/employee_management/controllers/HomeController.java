package com.example.employee_management.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HomeController {
    @GetMapping("/api/hello")
    public Object hello() {
        return new Message("Hello World");
    }

    record Message(String message) {}
}
