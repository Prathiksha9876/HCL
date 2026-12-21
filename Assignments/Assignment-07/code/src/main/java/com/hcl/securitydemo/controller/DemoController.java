package com.hcl.securitydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {

    @GetMapping("/public/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "access", "public");
    }

    @GetMapping("/admin/dashboard")
    public Map<String, String> adminDashboard() {
        return Map.of("message", "Welcome to the ADMIN dashboard");
    }

    @GetMapping("/student/profile")
    public Map<String, String> studentProfile() {
        return Map.of("message", "Welcome to the STUDENT profile");
    }
}
