package com.example.onlinecourses.model;

import jakarta.persistence.Entity;

@Entity
public class Instructor extends User {

    private String expertise;

    // Getter
    public String getExpertise() {
        return expertise;
    }

    // Setter
    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }
}
