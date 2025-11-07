package com.example.weather_data_api.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RootController {

    @Value("${spring.application.name:weather-data-api}")
    private String appName;

    @GetMapping("/")
    public String root() {
        return appName;
    }
}

