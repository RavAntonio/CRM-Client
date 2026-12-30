package com.eval.NewApp.controller;

import com.eval.NewApp.service.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvoiceController {

    private final InvoiceService invoiceService;

    @Autowired
    public InvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping("/getInvoicePrice")
    public ResponseEntity<Integer> getInvoicePrice() {
        try {
            Integer price = invoiceService.getInvoicePrice();
            return ResponseEntity.ok(price);  // Envoie la valeur récupérée
        } catch (Exception e) {
            return ResponseEntity.status(500).body(0);  // Retourne 0 en cas d'erreur
        }
    }
}

