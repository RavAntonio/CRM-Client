package com.eval.NewApp.controller;

import com.eval.NewApp.service.ClientService;
import com.eval.NewApp.model.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping("/clients")
    public String getClients(Model model) {
        List<Client> clients = clientService.getClientData();  // Appeler ton service pour récupérer les clients
        model.addAttribute("clients", clients);  // Ajouter la liste des clients au modèle
        return "listClients";  // Nom du fichier HTML Thymeleaf
    }

    @GetMapping("clientById/{id}")
    public String getClientById(@PathVariable int id, Model model) {
        Client client = clientService.getClientById(id);
        model.addAttribute("client", client);
        return "clientDetail";
    }

}
