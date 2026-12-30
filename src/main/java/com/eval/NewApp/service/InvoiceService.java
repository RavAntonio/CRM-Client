package com.eval.NewApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import com.eval.NewApp.model.InvoiceResponse;

import io.netty.handler.codec.http.HttpMethod;

import java.util.Map;

@Service
public class InvoiceService {

    private final RestTemplate restTemplate;

    public InvoiceService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Integer getInvoicePrice() {
        try {
            InvoiceResponse response = restTemplate.getForObject("http://localhost:8000/api/invoice-price",  InvoiceResponse.class);
            Integer invoicePrice = response.getInvoicePrice();
            return invoicePrice;
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());
            return 2;  // Retourne 2 en cas d'erreur
        }
    }

    
}


