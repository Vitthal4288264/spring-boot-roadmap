package com.springboot.intermediate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application for Phase 2 - Intermediate
 * 
 * This application demonstrates:
 * - Global exception handling with @ControllerAdvice
 * - JWT-based authentication and authorization
 * - Custom validation and error responses
 * - HATEOAS implementation
 * - Comprehensive testing with MockMvc
 * - API versioning strategies
 * - Spring Boot Actuator monitoring
 * - Custom health indicators
 */
@SpringBootApplication
public class Phase2IntermediateApplication {

    public static void main(String[] args) {
        SpringApplication.run(Phase2IntermediateApplication.class, args);
        System.out.println("🚀 Spring Boot Phase 2 - Intermediate Application Started Successfully!");
        System.out.println("🔐 Features: Error Handling, Security, JWT, Testing, Monitoring");
        System.out.println("📊 Access Actuator at: http://localhost:8080/actuator");
        System.out.println("🔑 Login endpoint: POST http://localhost:8080/api/v1/auth/login");
    }
}