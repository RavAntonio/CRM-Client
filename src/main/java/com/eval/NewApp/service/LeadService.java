package com.eval.NewApp.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.eval.NewApp.model.Lead;
import com.eval.NewApp.model.LeadResponse;

@Service
public class LeadService {
    private final RestTemplate restTemplate;

    public LeadService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Lead> getLeadData() {
        try {
            LeadResponse response = restTemplate.getForObject("http://localhost:8000/api/allLeads", LeadResponse.class);
            if (response == null || response.getLeads() == null) {
                System.out.println("No leads found or null response");
                return Collections.emptyList();  // Fallback to empty list
            }
            return response.getLeads();
        } catch (Exception e) {
            System.out.println("Error occurred: " + e.getMessage());  // Log any error
            return Collections.emptyList();  // Return empty list if there's an error
        }
    }
}
