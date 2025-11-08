package com.intern.springboot.employee_management.model;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class Employee {

    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(Long id, String name, String email, String phoneNumber, LocalDate dob) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
    }

    // Constructor không có ID (dùng khi tạo mới)
    public Employee(String name, String email, String phoneNumber, LocalDate dob) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dob = dob;
        // this.id = null; // Để JPA tự generate
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", email=" + email +
                ", phoneNumber=" + phoneNumber + ", dob=" + dob + "]";
    }
}
