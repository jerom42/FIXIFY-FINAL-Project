package com.example.fixify.models;

public class PortfolioItem {
    private String id;
    private String title;
    private int imageResId; // image resource ID
    private String description;
    private String providerId;
    private String imageUri;

    public PortfolioItem(String id, String title, String description, String providerId, String imageUri) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.providerId = providerId;
        this.imageUri = imageUri;
    }

    // Constructor for backward compatibility (without providerId and imageUri)
    public PortfolioItem(String id, String title, String description) {
        this(id, title, description, "", "");
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getProviderId() {
        return providerId;
    }

    public String getImageUri() {
        return imageUri;
    }

    public int getImageResId() { // <-- added getter
        return imageResId;
    }

    // Setters
    public void setImageUri(String imageUri) {
        this.imageUri = imageUri;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImageResId(int imageResId) { // <-- optional setter
        this.imageResId = imageResId;
    }
}
