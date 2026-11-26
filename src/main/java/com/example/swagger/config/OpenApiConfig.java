package com.example.swagger.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI configurarSwagger() {

        return new OpenAPI()
                .info(new Info()
                        .title("API de Shows do Luan Santana")
                        .description("API para gerenciamento de shows e ingressos")
                        .version("1.0.0"));
    }
}