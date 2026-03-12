package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    
    @Bean
    RestClient wiremockClient() {
        return RestClient.builder()
        .baseUrl("http://localhost:8081")
        .build();
    }
}
