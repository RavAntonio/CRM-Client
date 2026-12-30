package com.eval.NewApp.controller;

import com.eval.NewApp.service.LeadService;
import com.eval.NewApp.model.Lead;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class LeadController {

    @Autowired
    private LeadService leadService;

    @GetMapping("/leads")
    public String getLeads(Model model) {
        List<Lead> leads = leadService.getLeadData();  // Appeler ton service pour récupérer les leads
        model.addAttribute("leads", leads);  // Ajouter la liste des leads au modèle
        return "listLeads";  // Nom du fichier HTML Thymeleaf
    }
}