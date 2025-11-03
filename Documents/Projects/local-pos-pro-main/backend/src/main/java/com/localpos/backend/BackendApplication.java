package com.localpos.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("🚀 Local POS Pro Backend Started Successfully!");
        System.out.println("📍 API Base URL: http://localhost:8080/api/v1");
        System.out.println("📚 Swagger UI: http://localhost:8080/swagger-ui.html");
        System.out.println("💚 Health Check: http://localhost:8080/actuator/health");
        System.out.println("==============================================\n");
    }
}
