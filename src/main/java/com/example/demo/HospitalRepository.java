package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    @Query("select distinct d from Hospital h join h.departments d where h.id = :hospitalId order by d.id")
    List<Department> findDepartmentsByHospitalId(@Param("hospitalId") Long hospitalId);
}