package com.example.module;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.jetbrains.annotations.NotNull;

@Entity
@Table(name = "student")

public class Student {
    //Attributes
    @Id
    @Column(name = "roll")
    private int roll;
    @Column(name = "name")
    @NotNull
    private String name;
    @Column(name = "email")
    private String email;

    public Student() {
    }

    public Student(int roll, String name, String email) {
        this.roll = roll;
        this.email = email;
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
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
}
