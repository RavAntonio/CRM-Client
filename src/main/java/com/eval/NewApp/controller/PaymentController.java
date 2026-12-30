package com.eval.NewApp.controller;

import com.eval.NewApp.model.Payment;
import com.eval.NewApp.service.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ui.Model;
import java.util.List;
import java.util.Map;

@Controller
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @GetMapping("/getPayment")
    public ResponseEntity<Integer> getPaymentPrice() {
        try {
            Integer price = paymentService.getPaymentPrice();
            return ResponseEntity.ok(price);  // Envoie la valeur récupérée
        } catch (Exception e) {
            return ResponseEntity.status(500).body(0);  // Retourne 0 en cas d'erreur
        }
    }
    @GetMapping("/payment")
        public String getPayments(Model model) {
            List<Payment> payments = paymentService.getPaymentData();  // Appeler ton service pour récupérer les payments
            model.addAttribute("payments", payments);  // Ajouter la liste des payments au modèle
            return "listPayments";  // Nom du fichier HTML Thymeleaf
        }

    // @GetMapping("/payment/edit/{id}")
    //     public String editPayment(@PathVariable Long id, Model model) {
    //         Payment payment = paymentService.findById(id);
    //         model.addAttribute("payment", payment);
    //         return "editPayment";  // La page d'édition du paiement
    //     }
       
    @DeleteMapping("/delete/{idPayment}")
    public ResponseEntity<String> deletePayment(@PathVariable Long idPayment) {
        try {
            boolean isDeleted = paymentService.deletePaymentById(idPayment);
            if (isDeleted) {
                return ResponseEntity.ok("Payment successfully deleted");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Payment not found or failed to delete");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error occurred while deleting payment: " + e.getMessage());
        }
    }
    
    @PutMapping("/updatePayment/{idPayment}")
    public ResponseEntity<String> updatePayment(
            @PathVariable Long idPayment, 
            @RequestBody Map<String, Integer> requestBody) {
        try {
            Integer newAmount = requestBody.get("amount"); // Extraire uniquement le montant
            
            boolean isUpdated = paymentService.updatePaymentAmountById(idPayment, newAmount);
            
            if (isUpdated) {
                return ResponseEntity.ok("Payment amount successfully updated");
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Payment not found or failed to update");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error occurred while updating payment amount: " + e.getMessage());
        }
    }
    
    
    

            
    
    
}

