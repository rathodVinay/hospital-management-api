package com.hospitalApp.hosptial_learning.service;

import com.hospitalApp.hosptial_learning.model.MedicalRecord;
import com.hospitalApp.hosptial_learning.model.Doctor;
import com.hospitalApp.hosptial_learning.model.Patient;
import com.hospitalApp.hosptial_learning.model.Appointment;
import com.hospitalApp.hosptial_learning.repository.MedicalRecordRepository;
import com.hospitalApp.hosptial_learning.repository.DoctorRepository;
import com.hospitalApp.hosptial_learning.repository.PatientRepository;
import com.hospitalApp.hosptial_learning.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class MedicalRecordService {
    
    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;
    
    @Autowired
    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository,
                                PatientRepository patientRepository,
                                DoctorRepository doctorRepository,
                                AppointmentRepository appointmentRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }
    
    public List<MedicalRecord> getAllMedicalRecords() {
        return medicalRecordRepository.findAll();
    }
    
    public Optional<MedicalRecord> getMedicalRecordById(Long id) {
        return medicalRecordRepository.findById(id);
    }
    
    public List<MedicalRecord> getMedicalRecordsByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + patientId));
        return medicalRecordRepository.findByPatientOrderByVisitDateDesc(patient);
    }
    
    public List<MedicalRecord> getMedicalRecordsByDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + doctorId));
        return medicalRecordRepository.findByDoctor(doctor);
    }
    
    public MedicalRecord createMedicalRecord(MedicalRecord medicalRecord) {
        if (medicalRecord.getPatient() == null || medicalRecord.getPatient().getId() == null) {
            throw new IllegalArgumentException("Patient is required");
        }
        if (medicalRecord.getDoctor() == null || medicalRecord.getDoctor().getId() == null) {
            throw new IllegalArgumentException("Doctor is required");
        }
        
        Patient patient = patientRepository.findById(medicalRecord.getPatient().getId())
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + medicalRecord.getPatient().getId()));
        
        Doctor doctor = doctorRepository.findById(medicalRecord.getDoctor().getId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + medicalRecord.getDoctor().getId()));
        
        medicalRecord.setPatient(patient);
        medicalRecord.setDoctor(doctor);
        
        if (medicalRecord.getAppointment() != null && medicalRecord.getAppointment().getId() != null) {
            Appointment appointment = appointmentRepository.findById(medicalRecord.getAppointment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Appointment not found with id: " + medicalRecord.getAppointment().getId()));
            medicalRecord.setAppointment(appointment);
        }
        
        return medicalRecordRepository.save(medicalRecord);
    }
    
    public MedicalRecord updateMedicalRecord(Long id, MedicalRecord medicalRecordDetails) {
        MedicalRecord medicalRecord = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Medical record not found with id: " + id));
        
        if (medicalRecordDetails.getPatient() != null && medicalRecordDetails.getPatient().getId() != null) {
            Patient patient = patientRepository.findById(medicalRecordDetails.getPatient().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Patient not found with id: " + medicalRecordDetails.getPatient().getId()));
            medicalRecord.setPatient(patient);
        }
        
        if (medicalRecordDetails.getDoctor() != null && medicalRecordDetails.getDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(medicalRecordDetails.getDoctor().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + medicalRecordDetails.getDoctor().getId()));
            medicalRecord.setDoctor(doctor);
        }
        
        if (medicalRecordDetails.getAppointment() != null && medicalRecordDetails.getAppointment().getId() != null) {
            Appointment appointment = appointmentRepository.findById(medicalRecordDetails.getAppointment().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Appointment not found with id: " + medicalRecordDetails.getAppointment().getId()));
            medicalRecord.setAppointment(appointment);
        }
        
        if (medicalRecordDetails.getVisitDate() != null) {
            medicalRecord.setVisitDate(medicalRecordDetails.getVisitDate());
        }
        
        if (medicalRecordDetails.getDiagnosis() != null) {
            medicalRecord.setDiagnosis(medicalRecordDetails.getDiagnosis());
        }
        
        if (medicalRecordDetails.getSymptoms() != null) {
            medicalRecord.setSymptoms(medicalRecordDetails.getSymptoms());
        }
        
        if (medicalRecordDetails.getTreatment() != null) {
            medicalRecord.setTreatment(medicalRecordDetails.getTreatment());
        }
        
        if (medicalRecordDetails.getPrescription() != null) {
            medicalRecord.setPrescription(medicalRecordDetails.getPrescription());
        }
        
        if (medicalRecordDetails.getNotes() != null) {
            medicalRecord.setNotes(medicalRecordDetails.getNotes());
        }
        
        return medicalRecordRepository.save(medicalRecord);
    }
    
    public void deleteMedicalRecord(Long id) {
        if (!medicalRecordRepository.existsById(id)) {
            throw new IllegalArgumentException("Medical record not found with id: " + id);
        }
        medicalRecordRepository.deleteById(id);
    }
}

