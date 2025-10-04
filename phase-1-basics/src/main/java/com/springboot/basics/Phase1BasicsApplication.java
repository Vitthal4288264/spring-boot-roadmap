package com.springboot.basics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main Spring Boot Application for Phase 1 - Basics
 * 
 * This application demonstrates:
 * - Basic Spring Boot application setup
 * - Auto-configuration
 * - Component scanning
 * - Scheduling enablement
 */
@SpringBootApplication
@EnableScheduling
public class Phase1BasicsApplication {

    public static void main(String[] args) {
        SpringApplication.run(Phase1BasicsApplication.class, args);
        System.out.println("🚀 Spring Boot Phase 1 Application Started Successfully!");
        System.out.println("📚 Ready to learn Spring Boot basics!");
    }
}