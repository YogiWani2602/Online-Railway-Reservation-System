package com.bookingservices.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/debug")
@Slf4j
@CrossOrigin(origins = "*")
public class DebugController {
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        log.info("Health check endpoint called");
        return ResponseEntity.ok(Map.of(
            "status", "UP",
            "service", "BookingService",
            "timestamp", String.valueOf(System.currentTimeMillis())
        ));
    }
    
    @PostMapping("/test-request")
    public ResponseEntity<?> testRequest(@RequestBody Map<String, Object> payload) {
        log.info("Test request received: {}", payload);
        return ResponseEntity.ok(Map.of(
            "message", "Request received successfully",
            "receivedData", payload
        ));
    }
}