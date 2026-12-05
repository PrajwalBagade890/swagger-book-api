package com.example.bookapi;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
 @Bean public OpenAPI bookOpenAPI() { return new OpenAPI().info(new Info().title("Book Management API").version("1.0").description("Interactive documentation for book CRUD operations")); }
}
