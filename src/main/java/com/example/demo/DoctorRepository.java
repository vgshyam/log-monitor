package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Query("select d from Doctor d where d.department.id = :departmentId order by d.id")
    List<Doctor> findByDepartment(@Param("departmentId") Long departmentId);

    @Query("select d from Doctor d where d.department.id = :departmentId and d.yearsOfExperience > :years order by d.id")
    List<Doctor> findExperienced(@Param("years") int years, @Param("departmentId") Long departmentId);
}