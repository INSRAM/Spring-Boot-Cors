package com.spring.services_cors.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfiguration {


    @Bean
    public WebMvcConfigurer corsConfigurer(){
        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {
                // Mapping for 1 endpoint
                registry.addMapping("/greeting-javaconfig").allowedOrigins("http://localhost:9000");

                // Mapping for greeting API
                registry.addMapping("/greeting-javaconfig")
                        .allowedOrigins("http://localhost:9000")
                        .allowedMethods("GET", "POST");

                // Mapping for another endpoint
                registry.addMapping("/api/users/**")
                        .allowedOrigins("http://localhost:3000")
                        .allowedMethods("GET", "POST", "PUT", "DELETE");

                // Allow multiple origins on one mapping
                registry.addMapping("/api/products/**")
                        .allowedOrigins("http://localhost:3000", "http://localhost:4200")
                        .allowedMethods("*"); // all HTTP methods


                registry.addMapping("/**") // ✅ applies to all endpoints
                        .allowedOrigins("http://localhost:3000") // your allowed origin
                        .allowedMethods("*"); // allow all HTTP methods (GET, POST, PUT, DELETE, etc.)
            }
        };
    }
}
