package com.eval.NewApp.model;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentResponse {

    @JsonProperty("payment") // Correspond à la clé dans le JSON
    private Integer invoicePrice;

    @JsonProperty("Payments") // Utiliser l'annotation pour lier la clé "Payments"
    private List<Payment> payments;
    // Getter
    public Integer getPaymentPrice() {
        return invoicePrice;
    }

    // Setter
    public void setPaymentPrice(Integer invoicePrice) {
        this.invoicePrice = invoicePrice;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }
}
