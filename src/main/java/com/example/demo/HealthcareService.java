package com.example.demo;


import java.util.List;

public interface HealthcareService {
    Hospital createHospitalAndAssignDepartments(Hospital hospital, List<Department> departments);
    List<Department> getDepartmentsByHospitalId(Long hospitalId);
    List<Doctor> getDoctorsByDepartmentId(Long departmentId);
    List<Doctor> getDoctorsByExperienceAndDepartment(int yearsOfExperience, Long departmentId);
}