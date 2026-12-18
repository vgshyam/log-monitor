package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HealthcareController {

    @Autowired
    private HealthcareService service;

    @Autowired
    private DepartmentRepository departments;

    @PostMapping("/hospitals")
    public ResponseEntity<Hospital> create(@Valid @RequestBody CreateHospitalRequest request) {
        List<Department> foundDepartments = departments.findAllById(request.getDepartmentIds());
        if (foundDepartments.size() != request.getDepartmentIds().size()) {
            throw new ResourceNotFoundException("One or more departments not found");
        }

        Hospital hospital = new Hospital();
        hospital.setName(request.getName());

        Hospital saved = service.createHospitalAndAssignDepartments(hospital, foundDepartments);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/hospitals/{hospitalId}/departments")
    public List<Department> departments(@PathVariable Long hospitalId) {
        return service.getDepartmentsByHospitalId(hospitalId);
    }

    @GetMapping("/departments/{departmentId}/doctors")
    public List<Doctor> doctors(@PathVariable Long departmentId) {
        return service.getDoctorsByDepartmentId(departmentId);
    }

    @GetMapping("/departments/{departmentId}/doctors/experience")
    public List<Doctor> experienced(
            @PathVariable Long departmentId,
            @RequestParam Integer yearsOfExperience) {
        return service.getDoctorsByExperienceAndDepartment(yearsOfExperience, departmentId);
    }
}