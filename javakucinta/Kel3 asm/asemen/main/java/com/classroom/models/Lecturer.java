package com.classroom.models;

public class Lecturer extends User {
    private String department;

    public Lecturer(String name, String email, String department) {
        super(name, email);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Additional methods specific to Lecturer can be added here
}