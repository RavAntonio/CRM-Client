package com.eval.NewApp.model;

import java.util.List;
import java.util.Map;

public class DashboardResponse {
    private List<User> users;
    private Map<String, Datasheet> datasheet;
    private int totalTasks;
    private int totalLeads;
    private int totalProjects;
    private int totalClients;
    private Settings settings;
    public List<User> getUsers() {
        return users;
    }
    public void setUsers(List<User> users) {
        this.users = users;
    }
    public Map<String, Datasheet> getDatasheet() {
        return datasheet;
    }
    public void setDatasheet(Map<String, Datasheet> datasheet) {
        this.datasheet = datasheet;
    }
    public int getTotalTasks() {
        return totalTasks;
    }
    public void setTotalTasks(int totalTasks) {
        this.totalTasks = totalTasks;
    }
    public int getTotalLeads() {
        return totalLeads;
    }
    public void setTotalLeads(int totalLeads) {
        this.totalLeads = totalLeads;
    }
    public int getTotalProjects() {
        return totalProjects;
    }
    public void setTotalProjects(int totalProjects) {
        this.totalProjects = totalProjects;
    }
    public int getTotalClients() {
        return totalClients;
    }
    public void setTotalClients(int totalClients) {
        this.totalClients = totalClients;
    }
    public Settings getSettings() {
        return settings;
    }
    public void setSettings(Settings settings) {
        this.settings = settings;
    }

    // Getters et Setters
}
