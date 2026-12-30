package com.eval.NewApp.controller;

import com.eval.NewApp.service.AuthenticationService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationService authenticationService;

    
    public AuthController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ModelAndView login(@RequestParam String email, @RequestParam String password) {
        ModelAndView modelAndView = new ModelAndView();
        
        if (authenticationService.login(email, password) != null) {
            modelAndView.setViewName("redirect:/dashboard");
        } else {
            modelAndView.setViewName("login");  // Retourne la vue login.html si l'authentification échoue
        }
        
        return modelAndView;
    }
}
