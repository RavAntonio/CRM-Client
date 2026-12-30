package com.eval.NewApp.controller;

import com.eval.NewApp.service.ProjectService;
import com.eval.NewApp.model.Project;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping("/projects")
    public String getProjects(Model model) {
        List<Project> projects = projectService.getProjectData(); // Appeler ton service pour récupérer les projects
        model.addAttribute("projects", projects); // Ajouter la liste des projects au modèle
        return "listProjects"; // Nom du fichier HTML Thymeleaf
    }
}