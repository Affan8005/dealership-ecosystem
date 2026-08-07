package com.affan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {

    @Bean
    public WebClient partClient() {
        return WebClient.builder().baseUrl("http://localhost:8484/parts").build();
    }

    @Bean
    public WebClient serviceClient() {
        return WebClient.builder().baseUrl("http://localhost:8383/service").build();
    }

}
