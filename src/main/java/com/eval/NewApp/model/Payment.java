package com.eval.NewApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Payment {

    private Long id;
    
    @JsonProperty("external_id")
    private String externalId;
    
    private Long amount;
    
    private String description;
    
    @JsonProperty("payment_source")
    private String paymentSource;
    
    @JsonProperty("payment_date")
    private String paymentDate;
    
    @JsonProperty("integration_payment_id")
    private String integrationPaymentId;
    
    @JsonProperty("integration_type")
    private String integrationType;
    
    @JsonProperty("invoice_id")
    private Long invoiceId;
    
    @JsonProperty("deleted_at")
    private String deletedAt;
    
    @JsonProperty("created_at")
    private String createdAt;
    
    @JsonProperty("updated_at")
    private String updatedAt;

    // Getters and Setters with @JsonProperty annotations

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @JsonProperty("external_id")
    public String getExternalId() {
        return externalId;
    }

    @JsonProperty("external_id")
    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @JsonProperty("payment_source")
    public String getPaymentSource() {
        return paymentSource;
    }

    @JsonProperty("payment_source")
    public void setPaymentSource(String paymentSource) {
        this.paymentSource = paymentSource;
    }

    @JsonProperty("payment_date")
    public String getPaymentDate() {
        return paymentDate;
    }

    @JsonProperty("payment_date")
    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    @JsonProperty("integration_payment_id")
    public String getIntegrationPaymentId() {
        return integrationPaymentId;
    }

    @JsonProperty("integration_payment_id")
    public void setIntegrationPaymentId(String integrationPaymentId) {
        this.integrationPaymentId = integrationPaymentId;
    }

    @JsonProperty("integration_type")
    public String getIntegrationType() {
        return integrationType;
    }

    @JsonProperty("integration_type")
    public void setIntegrationType(String integrationType) {
        this.integrationType = integrationType;
    }

    @JsonProperty("invoice_id")
    public Long getInvoiceId() {
        return invoiceId;
    }

    @JsonProperty("invoice_id")
    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    @JsonProperty("deleted_at")
    public String getDeletedAt() {
        return deletedAt;
    }

    @JsonProperty("deleted_at")
    public void setDeletedAt(String deletedAt) {
        this.deletedAt = deletedAt;
    }

    @JsonProperty("created_at")
    public String getCreatedAt() {
        return createdAt;
    }

    @JsonProperty("created_at")
    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @JsonProperty("updated_at")
    public String getUpdatedAt() {
        return updatedAt;
    }

    @JsonProperty("updated_at")
    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", externalId='" + externalId + '\'' +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", paymentSource='" + paymentSource + '\'' +
                ", paymentDate='" + paymentDate + '\'' +
                ", integrationPaymentId='" + integrationPaymentId + '\'' +
                ", integrationType='" + integrationType + '\'' +
                ", invoiceId=" + invoiceId +
                ", deletedAt='" + deletedAt + '\'' +
                ", createdAt='" + createdAt + '\'' +
                ", updatedAt='" + updatedAt + '\'' +
                '}';
    }
}
