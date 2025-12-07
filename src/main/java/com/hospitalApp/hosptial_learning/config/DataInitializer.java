package com.hospitalApp.hosptial_learning.config;

import com.hospitalApp.hosptial_learning.model.*;
import com.hospitalApp.hosptial_learning.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final DepartmentRepository departmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    
    @Autowired
    public DataInitializer(DepartmentRepository departmentRepository,
                          DoctorRepository doctorRepository,
                          PatientRepository patientRepository,
                          AppointmentRepository appointmentRepository,
                          MedicalRecordRepository medicalRecordRepository) {
        this.departmentRepository = departmentRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (departmentRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Create Departments
        Department cardiology = new Department("Cardiology", 
            "Heart and cardiovascular system treatment", 
            "Dr. John Smith");
        cardiology = departmentRepository.save(cardiology);
        
        Department neurology = new Department("Neurology", 
            "Brain and nervous system treatment", 
            "Dr. Sarah Johnson");
        neurology = departmentRepository.save(neurology);
        
        Department pediatrics = new Department("Pediatrics", 
            "Medical care for infants, children, and adolescents", 
            "Dr. Michael Brown");
        pediatrics = departmentRepository.save(pediatrics);
        
        // Create Doctors
        Doctor doctor1 = new Doctor("Jane", "Doe", "jane.doe@hospital.com", 
            "1234567890", "Cardiologist", cardiology, 10);
        doctor1.setStatus(Doctor.DoctorStatus.AVAILABLE);
        doctor1 = doctorRepository.save(doctor1);
        
        Doctor doctor2 = new Doctor("Robert", "Wilson", "robert.wilson@hospital.com", 
            "2345678901", "Neurologist", neurology, 15);
        doctor2.setStatus(Doctor.DoctorStatus.AVAILABLE);
        doctor2 = doctorRepository.save(doctor2);
        
        Doctor doctor3 = new Doctor("Emily", "Davis", "emily.davis@hospital.com", 
            "3456789012", "Pediatrician", pediatrics, 8);
        doctor3.setStatus(Doctor.DoctorStatus.AVAILABLE);
        doctor3 = doctorRepository.save(doctor3);
        
        // Create Patients
        Patient patient1 = new Patient("John", "Patient", "john.patient@email.com", 
            "9876543210", LocalDate.of(1980, 1, 15), "Male", 
            "123 Main St, City, State");
        patient1.setBloodGroup("O+");
        patient1.setEmergencyContact("9876543211");
        patient1.setStatus(Patient.PatientStatus.ACTIVE);
        patient1 = patientRepository.save(patient1);
        
        Patient patient2 = new Patient("Mary", "Johnson", "mary.johnson@email.com", 
            "8765432109", LocalDate.of(1990, 5, 20), "Female", 
            "456 Oak Ave, City, State");
        patient2.setBloodGroup("A+");
        patient2.setEmergencyContact("8765432110");
        patient2.setStatus(Patient.PatientStatus.ACTIVE);
        patient2 = patientRepository.save(patient2);
        
        Patient patient3 = new Patient("David", "Williams", "david.williams@email.com", 
            "7654321098", LocalDate.of(2015, 8, 10), "Male", 
            "789 Pine Rd, City, State");
        patient3.setBloodGroup("B+");
        patient3.setEmergencyContact("7654321099");
        patient3.setStatus(Patient.PatientStatus.ACTIVE);
        patient3 = patientRepository.save(patient3);
        
        // Create Appointments
        Appointment appointment1 = new Appointment(patient1, doctor1, 
            LocalDateTime.now().plusDays(5).withHour(10).withMinute(0), 
            "Regular checkup");
        appointment1.setStatus(Appointment.AppointmentStatus.SCHEDULED);
        appointment1 = appointmentRepository.save(appointment1);
        
        Appointment appointment2 = new Appointment(patient2, doctor2, 
            LocalDateTime.now().plusDays(7).withHour(14).withMinute(30), 
            "Headache consultation");
        appointment2.setStatus(Appointment.AppointmentStatus.CONFIRMED);
        appointment2 = appointmentRepository.save(appointment2);
        
        // Create Medical Records
        MedicalRecord record1 = new MedicalRecord(patient1, doctor1, 
            LocalDateTime.now().minusDays(30), "Hypertension");
        record1.setSymptoms("High blood pressure, occasional headaches");
        record1.setTreatment("Prescribed medication and lifestyle changes");
        record1.setPrescription("Lisinopril 10mg daily");
        record1.setNotes("Patient advised to reduce salt intake and exercise regularly");
        record1.setAppointment(appointment1);
        medicalRecordRepository.save(record1);
        
        System.out.println("Sample data initialized successfully!");
        System.out.println("Created: 3 Departments, 3 Doctors, 3 Patients, 2 Appointments, 1 Medical Record");
    }
}

