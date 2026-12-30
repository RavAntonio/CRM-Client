package com.eval.NewApp.service;

import com.eval.NewApp.model.Client;
import com.eval.NewApp.model.ClientResponse; // Importer la classe ClientResponse

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class ClientService {

    private final RestTemplate restTemplate;

    public ClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Client> getClientData() {
        try {
            ClientResponse response = restTemplate.getForObject("http://localhost:8000/api/allClients", ClientResponse.class);
            if (response == null || response.getClients() == null) {
                System.out.println("No clients found or null response");
                return Collections.emptyList();  // Fallback to empty list
            }
            return response.getClients();
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());  // Log any error
            return Collections.emptyList();  // Return empty list if there's an error
        }
    }
    public Client getClientById(int id) {
        try {
            String url = "http://localhost:8000/api/getClientById/{id}";
            return restTemplate.getForObject(url, Client.class, id);
        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            return null; // Retourne null en cas d'erreur
        }
    }
    

}
