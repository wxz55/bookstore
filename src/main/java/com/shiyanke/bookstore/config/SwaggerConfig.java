package com.shiyanke.bookstore.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("书店经营管理系统 API")
                        .contact(new Contact()
                                .name("吴翔展")
                                .url("https://github.com/wuxiaozhan"))
                        .version("1.0")
                        .description("基于Spring Boot 3 + MyBatis-Plus的书店后台接口文档"));
    }
}