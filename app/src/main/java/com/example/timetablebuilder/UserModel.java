package com.example.timetablebuilder;

public class UserModel {
    private String fullName;
    private String email;

    // Empty constructor required for Firebase
    public UserModel() {
    }

    public UserModel(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    // Getters and Setters
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
