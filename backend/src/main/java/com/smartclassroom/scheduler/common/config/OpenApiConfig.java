package com.smartclassroom.scheduler.common.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Central OpenAPI documentation configuration with JWT security scheme.
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("AI-Powered Smart Classroom Scheduler API")
                        .version("1.0.0")
                        .description("Enterprise API surface for scheduling, security, and administration modules")
                        .contact(new Contact().name("Platform Engineering").email("platform@smartclassroom.dev"))
                        .license(new License().name("Proprietary").url("https://smartclassroom.dev/license")))
                .servers(List.of(
                        new Server().url("http://localhost:8080/api/v1").description("Local Development"),
                        new Server().url("https://api.smartclassroom.dev").description("Production")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components().addSecuritySchemes("bearerAuth",
                        new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("JWT access token for authenticated API calls")));
    }
}
