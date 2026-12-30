package com.eval.NewApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Project {

    private Long id;
    private String externalId;
    private String title;
    private String description;
    private Long statusId;
    private Long userAssignedId;
    private Long userCreatedId;
    private Long clientId;
    private Long invoiceId;
    private String deadline;
    private String deletedAt;
    private String createdAt;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @JsonProperty("status_id")
    public Long getStatusId() {
        return statusId;
    }

    @JsonProperty("status_id")
    public void setStatusId(Long statusId) {
        this.statusId = statusId;
    }

    @JsonProperty("user_assigned_id")
    public Long getUserAssignedId() {
        return userAssignedId;
    }

    @JsonProperty("user_assigned_id")
    public void setUserAssignedId(Long userAssignedId) {
        this.userAssignedId = userAssignedId;
    }

    @JsonProperty("user_created_id")
    public Long getUserCreatedId() {
        return userCreatedId;
    }

    @JsonProperty("user_created_id")
    public void setUserCreatedId(Long userCreatedId) {
        this.userCreatedId = userCreatedId;
    }

    @JsonProperty("client_id")
    public Long getClientId() {
        return clientId;
    }

    @JsonProperty("client_id")
    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    @JsonProperty("invoice_id")
    public Long getInvoiceId() {
        return invoiceId;
    }

    @JsonProperty("invoice_id")
    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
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
        return "Project{" +
                "id=" + id +
                ", externalId='" + externalId + '\'' +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", statusId=" + statusId +
                ", userAssignedId=" + userAssignedId +
                ", userCreatedId=" + userCreatedId +
                ", clientId=" + clientId +
                ", invoiceId=" + invoiceId +
                ", deadline='" + deadline + '\'' +
                ", deletedAt='" + deletedAt + '\'' +
                ", createdAt='" + createdAt + '\'' +
                ", updatedAt='" + updatedAt + '\'' +
                '}';
    }
}