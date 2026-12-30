package com.eval.NewApp.controller;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.eval.NewApp.model.Payment;
import com.eval.NewApp.service.RemiseService;

@Controller  // Utilise @RestController au lieu de @Controller (évite d'ajouter @ResponseBody)
public class RemiseController {

    private final RemiseService remiseService;

    // Injection via constructeur
    public RemiseController(RemiseService remiseService) {
        this.remiseService = remiseService;
    }
    @GetMapping("/remise")
    public String Remise() {
        return "remise";  // Retourne simplement la vue remise.html
    }

    @PutMapping("/updateRemise")
    public String updateRemise(@RequestBody Map<String, Integer> requestBody, Model model) {
        Integer pourcentage = requestBody.get("pourcentage");
        try {
            if (pourcentage == null) {
                model.addAttribute("error", "Le champ 'pourcentage' est requis");
                return "remise";  // Retourne la vue remise.html
            }

            boolean isUpdated = remiseService.updateRemise(pourcentage);

            if (isUpdated) {
                model.addAttribute("success", "Remise mise à jour avec succès");
            } else {
                model.addAttribute("error", "Remise introuvable ou mise à jour échouée");
            }
            return "remise";  // Retourne à la vue remise
        } catch (Exception e) {
            model.addAttribute("error", "Erreur lors de la mise à jour de la remise : " + e.getMessage());
            return "remise";  // Retourne la vue remise
        }
    }
}
