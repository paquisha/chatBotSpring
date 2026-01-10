package com.amaru.chatbottelegram.config;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de seguridad para Swagger
 * 
 * Esta configuración permite usar JWT en Swagger UI
 */
@Configuration
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    bearerFormat = "JWT",
    scheme = "bearer"
)
public class SwaggerSecurityConfig {
    // Configuración de seguridad para Swagger
}