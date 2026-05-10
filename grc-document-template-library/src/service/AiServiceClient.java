package com.internship.tool.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AiServiceClient {

    private final WebClient webClient = WebClient.create("http://localhost:5000");

    public String describeTemplate(String text) {
        return webClient.post()
                .uri("/describe")
                .bodyValue(text)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
