package com.eval.NewApp.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Client {

    private Long id;
    private String externalId;
    private String address;
    private String zipcode;
    private String city;
    private String companyName;
    private String vat;
    private String companyType;
    private Long clientNumber;
    private Long userId;
    private Long industryId;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @JsonProperty("company_name")
    public String getCompanyName() {
        return companyName;
    }

    @JsonProperty("company_name")
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getVat() {
        return vat;
    }

    public void setVat(String vat) {
        this.vat = vat;
    }

    @JsonProperty("company_type")
    public String getCompanyType() {
        return companyType;
    }

    @JsonProperty("company_type")
    public void setCompanyType(String companyType) {
        this.companyType = companyType;
    }

    @JsonProperty("client_number")
    public Long getClientNumber() {
        return clientNumber;
    }

    @JsonProperty("client_number")
    public void setClientNumber(Long clientNumber) {
        this.clientNumber = clientNumber;
    }

    @JsonProperty("user_id")
    public Long getUserId() {
        return userId;
    }

    @JsonProperty("user_id")
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @JsonProperty("industry_id")
    public Long getIndustryId() {
        return industryId;
    }

    @JsonProperty("industry_id")
    public void setIndustryId(Long industryId) {
        this.industryId = industryId;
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
        return "Client{" +
                "id=" + id +
                ", externalId='" + externalId + '\'' +
                ", address='" + address + '\'' +
                ", zipcode='" + zipcode + '\'' +
                ", city='" + city + '\'' +
                ", companyName='" + companyName + '\'' +
                ", vat='" + vat + '\'' +
                ", companyType='" + companyType + '\'' +
                ", clientNumber=" + clientNumber +
                ", userId=" + userId +
                ", industryId=" + industryId +
                ", deletedAt='" + deletedAt + '\'' +
                ", createdAt='" + createdAt + '\'' +
                ", updatedAt='" + updatedAt + '\'' +
                '}';
    }
}