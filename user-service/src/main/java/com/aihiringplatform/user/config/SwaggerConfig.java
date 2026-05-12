package com.aihiringplatform.user.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("AI Hiring Platform - User Service API")
                        .version("1.0")
                        .description("Production-grade JWT authentication and user management APIs")
                        .contact(new Contact()
                                .name("AI Hiring Platform")
                                .email("support@aihiringplatform.com")
                        )
                        .license(new License()
                                .name("Apache 2.0")
                        )
                );
    }
}
