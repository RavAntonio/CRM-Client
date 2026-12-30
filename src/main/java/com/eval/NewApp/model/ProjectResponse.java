package com.eval.NewApp.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProjectResponse {

    @JsonProperty("Projects") // Utiliser l'annotation pour lier la clé "Projects"
    private List<Project> projects;

    public List<Project> getProjects() {
        return projects;
    }

    public void setProjects(List<Project> projects) {
        this.projects = projects;
    }
}
