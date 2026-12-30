package com.eval.NewApp.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LeadResponse {

    @JsonProperty("Leads") // Utiliser l'annotation pour lier la clé "Leads"
    private List<Lead> leads;

    public List<Lead> getLeads() {
        return leads;
    }

    public void setLeads(List<Lead> leads) {
        this.leads = leads;
    }
}
