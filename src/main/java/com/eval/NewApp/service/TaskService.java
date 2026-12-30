package com.eval.NewApp.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.eval.NewApp.model.Task;
import com.eval.NewApp.model.TaskResponse;

@Service
public class TaskService {
    private final RestTemplate restTemplate;

    public TaskService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Task> getTaskData() {
        try {
            TaskResponse response = restTemplate.getForObject("http://localhost:8000/api/allTasks", TaskResponse.class);
            if (response == null || response.getTasks() == null) {
                System.out.println("No tasks found or null response");
                return Collections.emptyList();  // Fallback to empty list
            }
            return response.getTasks();
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());  // Log any error
            return Collections.emptyList();  // Return empty list if there's an error
        }
    }
}
