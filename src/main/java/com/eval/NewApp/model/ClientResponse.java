package com.eval.NewApp.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClientResponse {

    @JsonProperty("Clients") // Utiliser l'annotation pour lier la clé "Clients"
    private List<Client> clients;

    public List<Client> getClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }
}
