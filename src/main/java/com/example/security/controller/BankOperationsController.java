package com.example.security.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankOperationsController {

    private static final Logger logger = LoggerFactory.getLogger(BankOperationsController.class);

    @GetMapping("/home")
    public String showHomePage() {
        logger.info("Showing home page");
        return "home";
    }
    @GetMapping("/public")
    public String publicApi() {
        return "This is public";
    }

    @GetMapping("/user")
    public String userApi() {
        return "This is USER";
    }

    @GetMapping("/admin")
    public String adminApi() {
        return "This is ADMIN";
    }
}
