package com.example.demo;

import com.example.demo.*;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class HealthcareServiceTest {

    @Mock
    HospitalRepository hospitals;

    @Mock
    DepartmentRepository departments;

    @Mock
    DoctorRepository doctors;

    @InjectMocks
    HealthcareServiceImpl service;

    @Test
    public void createsHospitalWithDepartments() {
        Hospital h = new Hospital();
        h.setName("City");
        Department d = dept(1L, "Cardiology");

        when(departments.findAllById(List.of(1L))).thenReturn(List.of(d));
        when(hospitals.save(any())).thenAnswer(i -> {
            Hospital x = i.getArgument(0);
            x.setId(10L);
            return x;
        });

        Hospital out = service.createHospitalAndAssignDepartments(h, List.of(d));

        assertEquals(Long.valueOf(10L), out.getId());
        assertEquals(1, out.getDepartments().size());
        assertTrue(d.getHospitals().contains(out));
    }

    @Test(expected = ResourceNotFoundException.class)
    public void missingDepartmentRejectedOnCreate() {
        Hospital h = new Hospital();
        h.setName("City");
        service.createHospitalAndAssignDepartments(h, List.of(dept(99L, "Missing")));
    }

    @Test
    public void getsDepartments() {
        when(hospitals.existsById(1L)).thenReturn(true);
        when(hospitals.findDepartmentsByHospitalId(1L)).thenReturn(List.of(dept(2L, "Neuro")));
        assertEquals(1, service.getDepartmentsByHospitalId(1L).size());
    }

    @Test(expected = ResourceNotFoundException.class)
    public void missingHospitalRejected() {
        when(hospitals.existsById(1L)).thenReturn(false);
        service.getDepartmentsByHospitalId(1L);
    }

    @Test
    public void getsDoctors() {
        when(departments.existsById(2L)).thenReturn(true);
        when(doctors.findByDepartment(2L)).thenReturn(List.of(doc(1L, "A", 8)));
        assertEquals(1, service.getDoctorsByDepartmentId(2L).size());
    }

    @Test
    public void getsStrictlyMoreExperiencedDoctors() {
        when(departments.existsById(2L)).thenReturn(true);
        when(doctors.findExperienced(5, 2L)).thenReturn(List.of(doc(1L, "A", 8)));
        assertEquals(8, service.getDoctorsByExperienceAndDepartment(5, 2L).get(0).getYearsOfExperience());
    }

    @Test(expected = IllegalArgumentException.class)
    public void negativeExperienceRejected() {
        service.getDoctorsByExperienceAndDepartment(-1, 2L);
    }

    private Department dept(long id, String name) {
        Department d = new Department();
        d.setId(id);
        d.setName(name);
        return d;
    }

    private Doctor doc(long id, String name, int years) {
        Doctor d = new Doctor();
        d.setId(id);
        d.setName(name);
        d.setYearsOfExperience(years);
        return d;
    }
}