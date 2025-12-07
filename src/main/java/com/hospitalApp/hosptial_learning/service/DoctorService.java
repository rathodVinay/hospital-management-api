package com.hospitalApp.hosptial_learning.service;

import com.hospitalApp.hosptial_learning.model.Doctor;
import com.hospitalApp.hosptial_learning.model.Department;
import com.hospitalApp.hosptial_learning.repository.DoctorRepository;
import com.hospitalApp.hosptial_learning.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DoctorService {
    
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    
    @Autowired
    public DoctorService(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }
    
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }
    
    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }
    
    public List<Doctor> getDoctorsByDepartment(Long departmentId) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + departmentId));
        return doctorRepository.findByDepartment(department);
    }
    
    public List<Doctor> getDoctorsBySpecialization(String specialization) {
        return doctorRepository.findBySpecialization(specialization);
    }
    
    public List<Doctor> getDoctorsByStatus(Doctor.DoctorStatus status) {
        return doctorRepository.findByStatus(status);
    }
    
    public Doctor createDoctor(Doctor doctor) {
        if (doctorRepository.existsByEmail(doctor.getEmail())) {
            throw new IllegalArgumentException("Doctor with email '" + doctor.getEmail() + "' already exists");
        }
        return doctorRepository.save(doctor);
    }
    
    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + id));
        
        if (!doctor.getEmail().equals(doctorDetails.getEmail()) && 
            doctorRepository.existsByEmail(doctorDetails.getEmail())) {
            throw new IllegalArgumentException("Doctor with email '" + doctorDetails.getEmail() + "' already exists");
        }
        
        doctor.setFirstName(doctorDetails.getFirstName());
        doctor.setLastName(doctorDetails.getLastName());
        doctor.setEmail(doctorDetails.getEmail());
        doctor.setPhoneNumber(doctorDetails.getPhoneNumber());
        doctor.setSpecialization(doctorDetails.getSpecialization());
        doctor.setDepartment(doctorDetails.getDepartment());
        doctor.setYearsOfExperience(doctorDetails.getYearsOfExperience());
        doctor.setStatus(doctorDetails.getStatus());
        
        return doctorRepository.save(doctor);
    }
    
    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new IllegalArgumentException("Doctor not found with id: " + id);
        }
        doctorRepository.deleteById(id);
    }
}

