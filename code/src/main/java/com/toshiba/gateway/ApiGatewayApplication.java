package com.toshiba.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ApiGatewayApplication {
    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(ApiGatewayApplication.class);
        application.setAdditionalProfiles("dev"); // Set the active profile to 'dev'
        try {
            application.run(args);
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}