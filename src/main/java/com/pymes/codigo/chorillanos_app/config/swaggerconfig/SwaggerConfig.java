package com.pymes.codigo.chorillanos_app.config.swaggerconfig;

import java.util.Collections;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;

/**
 * Configuración de Swagger/OpenAPI para la documentación interactiva de la API.
 */
@Configuration
public class SwaggerConfig {

    /**
     * Configura el objeto OpenAPI con seguridad JWT tipo Bearer.
     */
    @Bean
    public OpenAPI customOpenAPI() {
        SecurityRequirement securityRequirement = new SecurityRequirement().addList("Bearer");
        return new OpenAPI()
                .info(apiInfo())
                .externalDocs(new ExternalDocumentation())
                .servers(servers())
                .security(Collections.singletonList(securityRequirement))
                .components(new Components().addSecuritySchemes("Bearer",
                        new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }

    /**
     * Información básica de la API.
     */
    private Info apiInfo() {
        return new Info()
                .title("Api_Rest_Chorillanos")
                .description("Esta API administra PYMES de empresa de alimentos");
    }

    /**
     * Lista de servidores donde se expone la API.
     */
    private List<Server> servers() {
        Server server = new Server()
                .url("http://localhost:8080")
                .description("API URL");
        return Collections.singletonList(server);
    }
}