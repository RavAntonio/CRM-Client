package com.eval.NewApp.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.eval.NewApp.model.Project;
import com.eval.NewApp.model.ProjectResponse;

@Service
public class ProjectService {
    private final RestTemplate restTemplate;

    public ProjectService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Project> getProjectData() {
        try {
            ProjectResponse response = restTemplate.getForObject("http://localhost:8000/api/allProjects", ProjectResponse.class);
            if (response == null || response.getProjects() == null) {
                System.out.println("No tasks found or null response");
                return Collections.emptyList();  // Fallback to empty list
            }
            return response.getProjects();
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());  // Log any error
            return Collections.emptyList();  // Return empty list if there's an error
        }
    }
}
