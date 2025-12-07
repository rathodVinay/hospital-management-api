package com.hospitalApp.hosptial_learning.repository;

import com.hospitalApp.hosptial_learning.model.Doctor;
import com.hospitalApp.hosptial_learning.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Doctor> findByDepartment(Department department);
    List<Doctor> findBySpecialization(String specialization);
    List<Doctor> findByStatus(Doctor.DoctorStatus status);
}

