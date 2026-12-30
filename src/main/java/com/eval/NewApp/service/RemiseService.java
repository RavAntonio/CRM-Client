package com.eval.NewApp.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Collections;
import java.util.Map;

@Service
public class RemiseService {

    private final RestTemplate restTemplate = new RestTemplate();

    public boolean updateRemise(Integer newPourcentage) {
        try {
            // Construire l'objet JSON avec "pourcentage" au lieu de "amount"
            Map<String, Integer> requestBody = Collections.singletonMap("remise", newPourcentage);

            // Définir les headers pour JSON
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Construire la requête avec body et headers
            HttpEntity<Map<String, Integer>> requestEntity = new HttpEntity<>(requestBody, headers);

            // URL de l'API Laravel
            String url = "http://localhost:8000/api/updateRemise/";

            // Envoyer la requête PUT
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.PUT, requestEntity, String.class);

            return response.getStatusCode() == HttpStatus.OK; // Vérifier si la mise à jour est réussie
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour de la remise : " + e.getMessage());
            return false; // Échec
        }
    }
}
