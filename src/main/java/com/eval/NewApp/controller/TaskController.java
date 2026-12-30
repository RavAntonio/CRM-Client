package com.eval.NewApp.controller;

import com.eval.NewApp.service.TaskService;
import com.eval.NewApp.model.Task;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public String getTasks(Model model) {
        List<Task> tasks = taskService.getTaskData();  // Appeler ton service pour récupérer les tasks
        model.addAttribute("tasks", tasks);  // Ajouter la liste des tasks au modèle
        return "listTasks";  // Nom du fichier HTML Thymeleaf
    }
}
