package com.example.demo_springboot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
    @Value("${myapp.api.version}")
    private String apiVersion;

    public String getApiVersion() {
        return apiVersion;
    }
}
