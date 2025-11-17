// models/JobRequest.java - Updated with category field
package com.example.fixify.models;

import java.io.Serializable;

public class JobRequest implements Serializable {
    private String id;
    private String title;
    private String description;
    private String budget;
    private String location;
    private String category;  // ADD THIS
    private String postedTime;
    private String status;
    private String clientId;
    private String clientName;

    // Constructors
    public JobRequest() {
    }

    public JobRequest(String id, String title, String description, String budget,
                      String location, String category, String postedTime) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.budget = budget;
        this.location = location;
        this.category = category;
        this.postedTime = postedTime;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCategory() {  // ADD THIS METHOD
        return category;
    }

    public void setCategory(String category) {  // ADD THIS METHOD
        this.category = category;
    }

    public String getPostedTime() {
        return postedTime;
    }

    public void setPostedTime(String postedTime) {
        this.postedTime = postedTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }
}