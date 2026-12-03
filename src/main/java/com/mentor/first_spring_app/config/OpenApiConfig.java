package com.mentor.first_spring_app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI studentApiInfo(){

        return new OpenAPI().info(new Info()
                .title("Student Management Api")
                .version("v2")
                .description("Spring Boot learning project: Student CRUD API"));

    }

}
