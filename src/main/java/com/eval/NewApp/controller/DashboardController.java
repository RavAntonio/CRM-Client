package com.eval.NewApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Controller  // Utilisation de @Controller pour retourner une vue
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @Autowired
    InvoiceController invoiceController;

    @Autowired
    PaymentController paymentController;


    @GetMapping
    public String getDashboard(Model model) {
        WebClient webClient = webClientBuilder.baseUrl("http://localhost:8000/api/dashboard").build();
        
        // Récupérer les données JSON
        Map<String, Object> response = webClient.get()
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    
        // Vérifier les données reçues
        System.out.println("Réponse API Laravel : " + response);
    
        //ajouter prix
        ResponseEntity<Integer> responseEntity = invoiceController.getInvoicePrice();
        Integer invoicePrice = responseEntity.getBody();  // Cela retourne l'objet Integer contenu dans ResponseEntity

        ResponseEntity<Integer> responseEntity2 = paymentController.getPaymentPrice();
        Integer payment = responseEntity2.getBody();  // Cela retourne l'objet Integer contenu dans ResponseEntity

        System.out.println("Données reçues Clients: " + response.get("totalClients"));

        if (response != null) {
            model.addAttribute("totalTasks", response.get("totalTasks"));
            model.addAttribute("totalLeads", response.get("totalLeads"));
            model.addAttribute("totalProjects", response.get("totalProjects"));
            model.addAttribute("totalClients", response.get("totalClients"));
            model.addAttribute("totalOffers", response.get("totalOffers"));
            model.addAttribute("totalPayments", response.get("totalPayments"));
            model.addAttribute("invoicePrice", invoicePrice/100);
            model.addAttribute("payment", payment/100);
            model.addAttribute("remise", response.get("remise"));
            model.addAttribute("datasheet",response.get("datasheet"));
        } else {
            model.addAttribute("totalTasks", "Données non disponibles");
            model.addAttribute("totalLeads", "Données non disponibles");
            model.addAttribute("totalProjects", "Données non disponibles");
            model.addAttribute("totalClients", "Données non disponibles");
        }
    
        return "dashboard"; // Affiche dashboard.html
    }
    
    
}
