package com.eval.NewApp.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TaskResponse {

    @JsonProperty("Tasks") // Utiliser l'annotation pour lier la clé "Tasks"
    private List<Task> tasks;

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
}
