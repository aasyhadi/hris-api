package com.hris.config;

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
                .info(
                        new Info()
                                .title("HRIS API")
                                .version("1.0.0")
                                .description("Human Resource Information System API using Spring Boot")
                                .contact(
                                        new Contact()
                                                .name("Your Name")
                                                .email("your@email.com")
                                )
                );
    }
}