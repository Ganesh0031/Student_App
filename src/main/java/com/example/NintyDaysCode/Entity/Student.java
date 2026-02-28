package com.example.NintyDaysCode.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String name;
    private  int marks;
    @Email
    @Column(nullable = false,unique = true,comment = "dublicated not allow")
    private String email;
    private String address;
    private String std;

    public Student() {
    }

    public Student(Long id, String name, int marks, String email, String address, String std) {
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
