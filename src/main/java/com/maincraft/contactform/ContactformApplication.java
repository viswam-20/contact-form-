package com.maincraft.contactform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application Class
 * This is the entry point for the Contact Form application
 * 
 * @SpringBootApplication annotation combines:
 * - @Configuration: Marks the class as a source of bean definitions
 * - @EnableAutoConfiguration: Enables Spring Boot's auto-configuration
 * - @ComponentScan: Scans for components in the current package
 */
@SpringBootApplication
public class ContactformApplication {

    /**
     * Main method to start the Spring Boot application
     * SpringApplication.run() bootstraps the application
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ContactformApplication.class, args);
        System.out.println("========================================");
        System.out.println("Contact Form Application Started!");
        System.out.println("Access the application at: http://localhost:8080");
        System.out.println("========================================");
    }
}
