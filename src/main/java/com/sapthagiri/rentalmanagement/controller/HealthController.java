package com.sapthagiri.rentalmanagement.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Minimal application health endpoint for local and deployment checks.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

    /**
     * Reports that the web application is running.
     *
     * @return the application status
     */
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
