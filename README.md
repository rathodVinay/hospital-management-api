# Hospital Management System API

A comprehensive RESTful API for managing hospital operations built with Spring Boot 3.5.8 and Java 21.

## Features

- **Department Management**: Create and manage hospital departments
- **Doctor Management**: Manage doctor profiles, specializations, and availability
- **Patient Management**: Maintain patient records and information
- **Appointment Scheduling**: Schedule and manage patient appointments
- **Medical Records**: Track patient medical history, diagnoses, and treatments

## Technology Stack

- **Framework**: Spring Boot 3.5.8
- **Java Version**: 21
- **Database**: PostgreSQL
- **ORM**: Spring Data JPA / Hibernate
- **Validation**: Jakarta Validation

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12 or higher

### Database Setup

1. **Install PostgreSQL** (if not already installed)
   - Download from: https://www.postgresql.org/download/
   - Or use Docker: `docker run --name postgres-hospital -e POSTGRES_PASSWORD=postgres -e POSTGRES_DB=hospitaldb -p 5432:5432 -d postgres`

2. **Create Database**
   ```sql
   CREATE DATABASE hospitaldb;
   ```

3. **Update Configuration**
   - Edit `src/main/resources/application.properties`
   - Update the following properties with your PostgreSQL credentials:
     ```properties
     spring.datasource.url=jdbc:postgresql://localhost:5432/hospitaldb
     spring.datasource.username=postgres
     spring.datasource.password=postgres
     ```

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Ensure PostgreSQL is running and the database is created
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

**Note**: The application will automatically create the necessary tables on first run (using `spring.jpa.hibernate.ddl-auto=update`)

## API Endpoints

### Departments

- `GET /api/departments` - Get all departments
- `GET /api/departments/{id}` - Get department by ID
- `POST /api/departments` - Create a new department
- `PUT /api/departments/{id}` - Update a department
- `DELETE /api/departments/{id}` - Delete a department

### Doctors

- `GET /api/doctors` - Get all doctors
- `GET /api/doctors/{id}` - Get doctor by ID
- `GET /api/doctors/department/{departmentId}` - Get doctors by department
- `GET /api/doctors/specialization/{specialization}` - Get doctors by specialization
- `GET /api/doctors/status/{status}` - Get doctors by status (AVAILABLE, ON_LEAVE, BUSY)
- `POST /api/doctors` - Create a new doctor
- `PUT /api/doctors/{id}` - Update a doctor
- `DELETE /api/doctors/{id}` - Delete a doctor

### Patients

- `GET /api/patients` - Get all patients
- `GET /api/patients/{id}` - Get patient by ID
- `GET /api/patients/status/{status}` - Get patients by status (ACTIVE, INACTIVE, DISCHARGED)
- `POST /api/patients` - Create a new patient
- `PUT /api/patients/{id}` - Update a patient
- `DELETE /api/patients/{id}` - Delete a patient

### Appointments

- `GET /api/appointments` - Get all appointments
- `GET /api/appointments/{id}` - Get appointment by ID
- `GET /api/appointments/patient/{patientId}` - Get appointments by patient
- `GET /api/appointments/doctor/{doctorId}` - Get appointments by doctor
- `GET /api/appointments/status/{status}` - Get appointments by status (SCHEDULED, CONFIRMED, COMPLETED, CANCELLED, NO_SHOW)
- `GET /api/appointments/date-range?start={startDateTime}&end={endDateTime}` - Get appointments by date range
- `POST /api/appointments` - Create a new appointment
- `PUT /api/appointments/{id}` - Update an appointment
- `DELETE /api/appointments/{id}` - Delete an appointment

### Medical Records

- `GET /api/medical-records` - Get all medical records
- `GET /api/medical-records/{id}` - Get medical record by ID
- `GET /api/medical-records/patient/{patientId}` - Get medical records by patient
- `GET /api/medical-records/doctor/{doctorId}` - Get medical records by doctor
- `POST /api/medical-records` - Create a new medical record
- `PUT /api/medical-records/{id}` - Update a medical record
- `DELETE /api/medical-records/{id}` - Delete a medical record

## Example API Requests

### Create a Department

```json
POST /api/departments
Content-Type: application/json

{
  "name": "Cardiology",
  "description": "Heart and cardiovascular system",
  "headOfDepartment": "Dr. John Smith"
}
```

### Create a Doctor

```json
POST /api/doctors
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane.doe@hospital.com",
  "phoneNumber": "1234567890",
  "specialization": "Cardiologist",
  "yearsOfExperience": 10,
  "status": "AVAILABLE"
}
```

### Create a Patient

```json
POST /api/patients
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Patient",
  "email": "john.patient@email.com",
  "phoneNumber": "9876543210",
  "dateOfBirth": "1980-01-15",
  "gender": "Male",
  "address": "123 Main St, City, State",
  "bloodGroup": "O+",
  "status": "ACTIVE"
}
```

### Create an Appointment

```json
POST /api/appointments
Content-Type: application/json

{
  "patient": {
    "id": 1
  },
  "doctor": {
    "id": 1
  },
  "appointmentDateTime": "2024-12-20T10:00:00",
  "reason": "Regular checkup",
  "status": "SCHEDULED"
}
```

### Create a Medical Record

```json
POST /api/medical-records
Content-Type: application/json

{
  "patient": {
    "id": 1
  },
  "doctor": {
    "id": 1
  },
  "visitDate": "2024-12-20T10:00:00",
  "diagnosis": "Hypertension",
  "symptoms": "High blood pressure, headaches",
  "treatment": "Prescribed medication and lifestyle changes",
  "prescription": "Lisinopril 10mg daily"
}
```

## Data Models

### Department
- `id` (Long)
- `name` (String, required, unique)
- `description` (String)
- `headOfDepartment` (String)

### Doctor
- `id` (Long)
- `firstName` (String, required)
- `lastName` (String, required)
- `email` (String, required, unique)
- `phoneNumber` (String, 10 digits)
- `specialization` (String, required)
- `department` (Department)
- `yearsOfExperience` (Integer)
- `status` (Enum: AVAILABLE, ON_LEAVE, BUSY)

### Patient
- `id` (Long)
- `firstName` (String, required)
- `lastName` (String, required)
- `email` (String, required, unique)
- `phoneNumber` (String, 10 digits)
- `dateOfBirth` (LocalDate)
- `gender` (String)
- `address` (String)
- `bloodGroup` (String)
- `emergencyContact` (String)
- `status` (Enum: ACTIVE, INACTIVE, DISCHARGED)

### Appointment
- `id` (Long)
- `patient` (Patient, required)
- `doctor` (Doctor, required)
- `appointmentDateTime` (LocalDateTime, required)
- `reason` (String)
- `status` (Enum: SCHEDULED, CONFIRMED, COMPLETED, CANCELLED, NO_SHOW)
- `notes` (String)
- `createdAt` (LocalDateTime, auto-generated)
- `updatedAt` (LocalDateTime, auto-generated)

### MedicalRecord
- `id` (Long)
- `patient` (Patient, required)
- `doctor` (Doctor, required)
- `appointment` (Appointment, optional)
- `visitDate` (LocalDateTime, required)
- `diagnosis` (String)
- `symptoms` (String)
- `treatment` (String)
- `prescription` (String)
- `notes` (String)
- `createdAt` (LocalDateTime, auto-generated)
- `updatedAt` (LocalDateTime, auto-generated)

## Error Handling

The API includes comprehensive error handling:

- **400 Bad Request**: Validation errors or invalid input
- **404 Not Found**: Resource not found
- **500 Internal Server Error**: Unexpected server errors

Error responses follow this format:

```json
{
  "error": "Error message here"
}
```

For validation errors:

```json
{
  "error": "Validation failed",
  "fieldErrors": {
    "email": "Email should be valid",
    "phoneNumber": "Phone number must be 10 digits"
  }
}
```

## Project Structure

```
src/main/java/com/hospitalApp/hosptial_learning/
├── controller/          # REST controllers
├── exception/          # Exception handlers
├── model/              # Entity models
├── repository/         # Data access layer
├── service/            # Business logic layer
└── HosptialLearningApplication.java
```

## Future Enhancements

- Authentication and Authorization (Spring Security)
- Pagination and Sorting
- Advanced search and filtering
- File uploads for medical documents
- Email notifications
- Reporting and analytics
- Integration with external systems

## License

This project is for educational purposes.

