package com.example.demo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class CreateHospitalRequest {

    @NotBlank
    private String name;

    @NotEmpty
    private List<Long> departmentIds;

    public String getName() {
        return name;
    }

    public void setName(String v) {
        this.name = v;
    }

    public List<Long> getDepartmentIds() {
        return departmentIds;
    }

    public void setDepartmentIds(List<Long> v) {
        this.departmentIds = v;
    }
}