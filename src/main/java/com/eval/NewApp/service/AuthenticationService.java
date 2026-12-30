package com.eval.NewApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthenticationService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    private final String LARAVEL_API_URL = "http://localhost:8000/api/login"; // URL de ton API Laravel

    public String login(String email, String password) {
        Map<String, String> credentials = new HashMap<>();
        credentials.put("email", email);
        credentials.put("password", password);
    
        // Le blocage du thread ici rend l'opération synchrone
        return webClientBuilder.baseUrl(LARAVEL_API_URL)
                .build()
                .post()
                .bodyValue(credentials)
                .retrieve()
                .onStatus(
                        status -> status.is4xxClientError() || status.is5xxServerError(),
                        clientResponse -> Mono.error(new RuntimeException("Error during authentication"))
                )
                .bodyToMono(String.class)  // Retourne la réponse sous forme de String
                .block();  // Bloque le thread jusqu'à ce que la réponse arrive
    }
    
}
