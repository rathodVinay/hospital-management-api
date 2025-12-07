package com.hospitalApp.hosptial_learning.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
public class RootController {
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getApiInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("message", "Hospital Management System API");
        info.put("version", "1.0.0");
        info.put("endpoints", Map.of(
            "departments", "/api/departments",
            "doctors", "/api/doctors",
            "patients", "/api/patients",
            "appointments", "/api/appointments",
            "medical-records", "/api/medical-records"
        ));
        return ResponseEntity.ok(info);
    }
}

