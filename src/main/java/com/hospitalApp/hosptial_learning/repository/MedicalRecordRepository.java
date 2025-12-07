package com.hospitalApp.hosptial_learning.repository;

import com.hospitalApp.hosptial_learning.model.MedicalRecord;
import com.hospitalApp.hosptial_learning.model.Doctor;
import com.hospitalApp.hosptial_learning.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
    List<MedicalRecord> findByPatient(Patient patient);
    List<MedicalRecord> findByDoctor(Doctor doctor);
    List<MedicalRecord> findByPatientOrderByVisitDateDesc(Patient patient);
}

