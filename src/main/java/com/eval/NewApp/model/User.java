package com.eval.NewApp.model;

public class User {
    private String externalId;
    private String name;
    private String email;
    private String avatar;
    private Department[] department;
    
    public String getExternalId() {
        return externalId;
    }
    public void setExternalId(String externalId) {
        this.externalId = externalId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getAvatar() {
        return avatar;
    }
    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }
    public Department[] getDepartment() {
        return department;
    }
    public void setDepartment(Department[] department) {
        this.department = department;
    }

    // Getters et Setters
}
