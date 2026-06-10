package com.shiyanke.bookstore.config;


import org.springdoc.core.customizers.OperationCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.HandlerMethod;

@Configuration
public class Knife4jConfig {

    @Bean
    public OperationCustomizer customGlobalHeaders() {
        return (operation, handlerMethod) -> {
            operation.addParametersItem(new io.swagger.v3.oas.models.parameters.Parameter()
                    .name("Authorization")
                    .in("header")
                    .description("JWT Token，格式：Bearer {token}")
                    .required(false)
                    .schema(new io.swagger.v3.oas.models.media.StringSchema()._default("Bearer ")));
            return operation;
        };
    }
}
