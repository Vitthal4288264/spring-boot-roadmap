package com.springboot.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Eureka Server Application for Service Discovery
 * 
 * This application demonstrates:
 * - Service discovery using Netflix Eureka
 * - Microservices registration and discovery
 * - Spring Cloud ecosystem basics
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
        System.out.println("🔍 Eureka Server Started Successfully!");
        System.out.println("🌐 Eureka Dashboard: http://localhost:8761");
        System.out.println("📊 Service Registry is ready for microservices");
    }
}