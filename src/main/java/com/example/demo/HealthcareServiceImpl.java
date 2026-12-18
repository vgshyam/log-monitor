package com.example.demo;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class HealthcareServiceImpl implements HealthcareService {

    private final HospitalRepository hospitals;
    private final DepartmentRepository departments;
    private final DoctorRepository doctors;

    public HealthcareServiceImpl(
            HospitalRepository hospitals,
            DepartmentRepository departments,
            DoctorRepository doctors) {
        this.hospitals = hospitals;
        this.departments = departments;
        this.doctors = doctors;
    }

    @Override
    @Transactional
    public Hospital createHospitalAndAssignDepartments(Hospital hospital, List<Department> departmentList) {
        if (departmentList == null || departmentList.isEmpty()) {
            throw new IllegalArgumentException("Departments list cannot be empty");
        }

        List<Long> ids = departmentList.stream()
                .map(Department::getId)
                .toList();

        List<Department> persisted = departments.findAllById(ids);
        if (persisted.size() != ids.size()) {
            throw new ResourceNotFoundException("One or more departments were not found");
        }

        hospital.setDepartments(new ArrayList<>(persisted));
        for (Department d : persisted) {
            if (d.getHospitals() == null) {
                d.setHospitals(new ArrayList<>());
            }
            if (!d.getHospitals().contains(hospital)) {
                d.getHospitals().add(hospital);
            }
        }

        return hospitals.save(hospital);
    }

    @Override
    public List<Department> getDepartmentsByHospitalId(Long hospitalId) {
        if (!hospitals.existsById(hospitalId)) {
            throw new ResourceNotFoundException("Hospital not found: " + hospitalId);
        }
        return hospitals.findDepartmentsByHospitalId(hospitalId);
    }

    @Override
    public List<Doctor> getDoctorsByDepartmentId(Long departmentId) {
        if (!departments.existsById(departmentId)) {
            throw new ResourceNotFoundException("Department not found: " + departmentId);
        }
        return doctors.findByDepartment(departmentId);
    }

    @Override
    public List<Doctor> getDoctorsByExperienceAndDepartment(int yearsOfExperience, Long departmentId) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative");
        }
        if (!departments.existsById(departmentId)) {
            throw new ResourceNotFoundException("Department not found: " + departmentId);
        }
        return doctors.findExperienced(yearsOfExperience, departmentId);
    }
}