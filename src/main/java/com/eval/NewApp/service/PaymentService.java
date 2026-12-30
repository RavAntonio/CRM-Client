package com.eval.NewApp.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import com.eval.NewApp.model.PaymentResponse;
import com.eval.NewApp.model.Payment;
import com.eval.NewApp.model.PaymentResponse;

import io.netty.handler.codec.http.HttpMethod;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class PaymentService {

    @Autowired
    private final RestTemplate restTemplate;

    public PaymentService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Integer getPaymentPrice() {
        try {
            PaymentResponse response = restTemplate.getForObject("http://localhost:8000/api/payment",  PaymentResponse.class);
            Integer paymentPrice = response.getPaymentPrice();
            return paymentPrice;
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
            return 2;  // Retourne 2 en cas d'erreur
        }
    }
    public List<Payment> getPaymentData() {
        try {
            PaymentResponse response = restTemplate.getForObject("http://localhost:8000/api/allPayments", PaymentResponse.class);
            if (response == null || response.getPayments() == null) {
                System.out.println("No tasks found or null response");
                return Collections.emptyList();  // Fallback to empty list
            }
            return response.getPayments();
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());  // Log any error
            return Collections.emptyList();  // Return empty list if there's an error
        }
    }

    public boolean deletePaymentById(Long idPayment) {
        try {
            // Utilise le port 8000 si ton API Laravel y est déployée
            String url = "http://localhost:8000/api/deleteById/{idPayment}";
            // Passe la valeur de idPayment en argument pour remplacer le placeholder
            restTemplate.delete(url, idPayment);
            return true;  // Retourne true si la suppression est réussie
        } catch (Exception e) {
            System.out.println("Error occurred while deleting payment: " + e.getMessage());
            return false;  // Retourne false si la suppression échoue
        }
    }

    public boolean updatePaymentAmountById(Long idPayment, Integer newAmount) {
        try {
            // Construire l'objet JSON contenant uniquement le montant
            Map<String, Integer> requestBody = Collections.singletonMap("amount", newAmount);
    
            // URL de l'API Laravel pour la mise à jour du paiement
            String url = "http://localhost:8000/api/updateById/{id}";
    
            // Envoyer uniquement l'amount via PUT
            restTemplate.put(url, requestBody, idPayment);
            
            return true;  // Mise à jour réussie
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour du paiement : " + e.getMessage());
            return false;  // Échec de la mise à jour
        }
    }
    


    
}


