package com.litethinking.orders.api.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/config")
public class ConfigTestController {

    @Value("${app.message:default}")
    private String message;

    @GetMapping("/test")
    public Map<String, String> testConfig() {
        return Map.of("message", message);
    }
}
