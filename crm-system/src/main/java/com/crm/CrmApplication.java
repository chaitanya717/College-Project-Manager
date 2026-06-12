package com.crm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAsync
@EnableScheduling
public class CrmApplication {
    public static void main(String[] args) {
        SpringApplication.run(CrmApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("   CRM System Started Successfully!");
        System.out.println("   URL: http://localhost:8080");
        System.out.println("   Admin: admin@crm.com / admin123");
        System.out.println("========================================\n");
    }
}
