package com.example.demo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String specialty;
    private int yearsOfExperience;

    @ManyToOne(optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    @JsonIgnoreProperties({"doctors", "hospitals"})
    private Department department;

    public Long getId() {
        return id;
    }

    public void setId(Long v) {
        this.id = v;
    }

    public String getName() {
        return name;
    }

    public void setName(String v) {
        this.name = v;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String v) {
        this.specialty = v;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int v) {
        this.yearsOfExperience = v;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department v) {
        this.department = v;
    }
}