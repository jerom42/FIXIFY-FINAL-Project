package com.example.fixify.models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private String location;
    private UserRole role;
    private String avatar;
    private List<String> services;

    // Main constructor (used for most of the operation)
    public User(String userId, String firstName, String lastName, String email,
                String password, String phone, String location, UserRole role, String avatar, List<String> services) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.location = location;
        this.role = role;
        this.avatar = avatar;
        this.services = services != null ? services : new ArrayList<>();
    }

    // Alternate constructor for RegisterActivity (full name sya)
    public User(String userId, String fullName, String email, String password,
                UserRole role, String phone, String location) {
        this.userId = userId;
        this.email = email;
        this.password = password;
        this.role = role;
        this.phone = phone;
        this.location = location;

        // for splitting full name into first and last name
        if (fullName != null && fullName.contains(" ")) {
            String[] parts = fullName.split(" ", 2);
            this.firstName = parts[0];
            this.lastName = parts[1];
        } else {
            this.firstName = fullName;
            this.lastName = "";
        }
        this.avatar = "";
    }

    // Getters
    public String getUserId() { return userId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getPhone() { return phone; }

    public String getLocation() { return location; }
    public UserRole getRole() { return role; }
    public String getAvatar() { return avatar; }

    public List<String> getServices() { return services; }
    public String getProfileImage() {
        return this.avatar;
    }


    //for ClientProfileActivity
    public String getName() {
        if (lastName == null || lastName.isEmpty()) {
            return firstName != null ? firstName : "";
        }
        return firstName + " " + lastName;
    }


    public void setAvatar(String avatar) { this.avatar = avatar; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setLocation(String location) { this.location = location; }
}
