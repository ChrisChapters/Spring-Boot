package com.example.financialsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point of the Financial System Spring Boot application.
 * This class bootstraps the entire Spring context and starts the embedded server.
 */
@SpringBootApplication
public class FinancialSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinancialSystemApplication.class, args);
    }
}
