package com.example.cicd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@SpringBootApplication
@RestController
public class Tp30Application {
    public static void main(String[] args) {
        SpringApplication.run(Tp30Application.class, args);
    }

    @GetMapping("/api/status")
    public Map<String, String> status() {
        return Map.of("service", "tp30-cicd-jenkins", "status", "UP");
    }
}
