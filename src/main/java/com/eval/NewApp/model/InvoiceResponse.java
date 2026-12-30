package com.eval.NewApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceResponse {

    @JsonProperty("total_price") // Correspond à la clé dans le JSON
    private Integer invoicePrice;

    // Getter
    public Integer getInvoicePrice() {
        return invoicePrice;
    }

    // Setter
    public void setInvoicePrice(Integer invoicePrice) {
        this.invoicePrice = invoicePrice;
    }
}
