package com.eval.NewApp.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class DashboardService {

    private final WebClient webClient;

    public DashboardService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl("http://localhost:8000/api").build();
    }

    public Mono<String> getDashboardData() {
        return webClient.get()
                .uri("/dashboard")
                .retrieve()
                .bodyToMono(String.class);
    }
}
