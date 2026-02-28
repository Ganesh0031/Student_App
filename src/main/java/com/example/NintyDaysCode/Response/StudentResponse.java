package com.example.NintyDaysCode.Response;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;

public class StudentResponse {
    private  Long id;
    private String name;
    private  int marks;
    private String email;
    private String address;
    private String std;

    public StudentResponse() {
    }

    public StudentResponse(Long id, String name, int marks, String email, String address, String std) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.email = email;
        this.address = address;
        this.std = std;
    }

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

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getStd() {
        return std;
    }

    public void setStd(String std) {
        this.std = std;
    }
}
