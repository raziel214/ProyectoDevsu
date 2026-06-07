package com.devsu.quimbaya.cuentas.infrastructure.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de OpenAPI/Swagger con esquema de seguridad Bearer JWT
 * (botón "Authorize" en Swagger UI para pegar el token de Keycloak).
 */
@Configuration
public class OpenApiConfig {

    private static final String SCHEME_NAME = "bearer-jwt";

    @Bean
    public OpenAPI cuentasOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MS Cuentas API")
                        .version("1.0.0")
                        .description("Microservicio de Cuentas y Movimientos — Prueba técnica Devsu"))
                .addSecurityItem(new SecurityRequirement().addList(SCHEME_NAME))
                .components(new Components().addSecuritySchemes(SCHEME_NAME,
                        new SecurityScheme()
                                .name(SCHEME_NAME)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }

    /**
     * Documenta el 401 en TODOS los endpoints (la seguridad protege todo),
     * para que Swagger no lo marque como "Undocumented".
     */
    @Bean
    public OpenApiCustomizer respuestasComunesDeSeguridad() {
        return openApi -> openApi.getPaths().values().forEach(pathItem ->
                pathItem.readOperations().forEach(operation -> operation.getResponses()
                        .addApiResponse("401", new ApiResponse()
                                .description("No autorizado: token ausente, inválido o expirado"))));
    }
}
