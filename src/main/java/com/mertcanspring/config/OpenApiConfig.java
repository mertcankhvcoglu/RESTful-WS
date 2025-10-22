package com.mertcanspring.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                contact = @Contact(
                        name = "Mertcan Kahvecioglu",
                        email = "mertcan.khvcoglu@gmail.com"
                ),
                description = "OpenApi documentation for Spring Boot Project in GIB Teknoloji Internship by Mertcan Kahvecioglu",
                title = "Spring Boot Crud Project",
                version = "1.0",
                license = @License(
                        name = "License name",
                        url = "https://license-url.com"
                ),
                termsOfService = "All rights are not belongs to nobody"
        ),
        servers = {
                @Server(
                        description = "Local Environment",
                        url = "http://localhost:8080"
                ),
                @Server(
                        description = "PROD Environment",
                        url = "http://different-prod-url.com"
                )
        }
)
public class OpenApiConfig {
}
