package com.example.component;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Main entry point for the order-service Spring Boot application.
 * 
 * The @SpringBootApplication annotation enables:
 * - Auto-configuration: Automatically configures Spring application based on jar dependencies
 * - Component scanning: Scans for @Component, @Service, @Repository annotations
 * - Property configuration: Loads application.properties and application.yml
 */
@SpringBootApplication
@ComponentScan(basePackages = {"com.example.component"})
public class OrderServiceApplication {

    /**
     * Main method - entry point for the Spring Boot application.
     * 
     * @param args command-line arguments passed to the application
     */
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

}
