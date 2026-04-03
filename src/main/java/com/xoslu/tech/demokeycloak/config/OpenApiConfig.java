package com.xoslu.tech.demokeycloak.config;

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

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                // 🔹 Version OpenAPI (important pour Swagger UI)
                .openapi("3.0.1")

                // 🔹 Informations générales API
                .info(new Info()
                        .title("Admin Keyclaok")
                        .version("1.0.0")
                        .description("""
                                Administration de Keyclaok
                                """)
                        .termsOfService("https://keycloak.com/terms")

                        // 🔹 Contact
                        .contact(new Contact()
                                .name("Equipe Keycloak IT")
                                .email("support@keycloak.com")
                                .url("https://keycloak.com"))

                        // 🔹 Licence
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0"))
                )

                // 🔹 Serveurs disponibles
                .servers(List.of(

                        new Server()
                                .url("http://localhost:8080/api/v1")
                                .description("Local DEV Server"),

                        new Server()
                                .url("http://localhost:8088/api/v1")
                                .description("Docker Local"),

                        new Server()
                                .url("https://api.keycloak.com")
                                .description("Production Server")

                ))

                // 🔹 Sécurité JWT / Bearer
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes("bearerAuth",

                                new SecurityScheme()
                                        .name("bearerAuth")
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .bearerFormat("JWT")
                                        .description("Authentification JWT Bearer Token")
                        )
                )

                // 🔹 Security globale appliquée à toutes les APIs
                .addSecurityItem(new SecurityRequirement()
                        .addList("bearerAuth"));
    }
}
