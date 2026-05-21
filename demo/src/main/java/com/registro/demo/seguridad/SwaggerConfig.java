package com.registro.demo.seguridad;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final String SECURITY_SCHEME_NAME =
            "bearerAuth";

    @Bean
    public OpenAPI openAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title(
                                "API REST - Matrícula de Vehículos"
                        )

                        .version("1.0.0")

                        .description("""
                                API REST para la gestión de conductores,
                                vehículos y multas.

                                Proyecto académico desarrollado por:
                                - Alex Xavier Tenelema Montero
                                """)

                        .license(
                                new License()
                                        .name("Uso académico")
                        )
                )

                // Activa autenticación JWT en Swagger
                .addSecurityItem(
                        new SecurityRequirement()
                                .addList(SECURITY_SCHEME_NAME)
                )

                .components(new Components()

                        .addSecuritySchemes(
                                SECURITY_SCHEME_NAME,

                                new SecurityScheme()

                                        .name(
                                                SECURITY_SCHEME_NAME
                                        )

                                        .type(
                                                SecurityScheme.Type.HTTP
                                        )

                                        .scheme("bearer")

                                        .bearerFormat("JWT")
                        )
                );
    }
}
