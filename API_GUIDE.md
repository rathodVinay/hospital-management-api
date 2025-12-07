# REST API Usage Guide

## Base URL
```
http://localhost:8080
```

## Quick Start

### 1. Check API Status
```bash
GET http://localhost:8080/
```
**Response**: Returns all available endpoints

---

## API Endpoints

### 📋 Departments

#### Get All Departments
```bash
GET http://localhost:8080/api/departments
```

#### Get Department by ID
```bash
GET http://localhost:8080/api/departments/1
```

#### Create Department
```bash
POST http://localhost:8080/api/departments
Content-Type: application/json

{
  "name": "Cardiology",
  "description": "Heart and cardiovascular system treatment",
  "headOfDepartment": "Dr. John Smith"
}
```

#### Update Department
```bash
PUT http://localhost:8080/api/departments/1
Content-Type: application/json

{
  "name": "Cardiology",
  "description": "Updated description",
  "headOfDepartment": "Dr. Jane Doe"
}
```

#### Delete Department
```bash
DELETE http://localhost:8080/api/departments/1
```

---

### 👨‍⚕️ Doctors

#### Get All Doctors
```bash
GET http://localhost:8080/api/doctors
```

#### Get Doctor by ID
```bash
GET http://localhost:8080/api/doctors/1
```

#### Get Doctors by Department
```bash
GET http://localhost:8080/api/doctors/department/1
```

#### Get Doctors by Specialization
```bash
GET http://localhost:8080/api/doctors/specialization/Cardiologist
```

#### Get Doctors by Status
```bash
GET http://localhost:8080/api/doctors/status/AVAILABLE
```
**Status values**: `AVAILABLE`, `ON_LEAVE`, `BUSY`

#### Create Doctor
```bash
POST http://localhost:8080/api/doctors
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane.doe@hospital.com",
  "phoneNumber": "1234567890",
  "specialization": "Cardiologist",
  "yearsOfExperience": 10,
  "status": "AVAILABLE",
  "department": {
    "id": 1
  }
}
```

#### Update Doctor
```bash
PUT http://localhost:8080/api/doctors/1
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Doe",
  "email": "jane.doe@hospital.com",
  "phoneNumber": "1234567890",
  "specialization": "Cardiologist",
  "yearsOfExperience": 12,
  "status": "AVAILABLE",
  "department": {
    "id": 1
  }
}
```

#### Delete Doctor
```bash
DELETE http://localhost:8080/api/doctors/1
```

---

### 👤 Patients

#### Get All Patients
```bash
GET http://localhost:8080/api/patients
```

#### Get Patient by ID
```bash
GET http://localhost:8080/api/patients/1
```

#### Get Patients by Status
```bash
GET http://localhost:8080/api/patients/status/ACTIVE
```
**Status values**: `ACTIVE`, `INACTIVE`, `DISCHARGED`

#### Create Patient
```bash
POST http://localhost:8080/api/patients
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
  "emergencyContact": "9876543211",
  "status": "ACTIVE"
}
```

#### Update Patient
```bash
PUT http://localhost:8080/api/patients/1
Content-Type: application/json

{
  "firstName": "John",
  "lastName": "Patient",
  "email": "john.patient@email.com",
  "phoneNumber": "9876543210",
  "dateOfBirth": "1980-01-15",
  "gender": "Male",
  "address": "456 Updated St, City, State",
  "bloodGroup": "O+",
  "emergencyContact": "9876543211",
  "status": "ACTIVE"
}
```

#### Delete Patient
```bash
DELETE http://localhost:8080/api/patients/1
```

---

### 📅 Appointments

#### Get All Appointments
```bash
GET http://localhost:8080/api/appointments
```

#### Get Appointment by ID
```bash
GET http://localhost:8080/api/appointments/1
```

#### Get Appointments by Patient
```bash
GET http://localhost:8080/api/appointments/patient/1
```

#### Get Appointments by Doctor
```bash
GET http://localhost:8080/api/appointments/doctor/1
```

#### Get Appointments by Status
```bash
GET http://localhost:8080/api/appointments/status/SCHEDULED
```
**Status values**: `SCHEDULED`, `CONFIRMED`, `COMPLETED`, `CANCELLED`, `NO_SHOW`

#### Get Appointments by Date Range
```bash
GET http://localhost:8080/api/appointments/date-range?start=2024-12-01T00:00:00&end=2024-12-31T23:59:59
```

#### Create Appointment
```bash
POST http://localhost:8080/api/appointments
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
  "status": "SCHEDULED",
  "notes": "First visit"
}
```

#### Update Appointment
```bash
PUT http://localhost:8080/api/appointments/1
Content-Type: application/json

{
  "patient": {
    "id": 1
  },
  "doctor": {
    "id": 1
  },
  "appointmentDateTime": "2024-12-20T11:00:00",
  "reason": "Follow-up checkup",
  "status": "CONFIRMED",
  "notes": "Patient confirmed"
}
```

#### Delete Appointment
```bash
DELETE http://localhost:8080/api/appointments/1
```

---

### 📋 Medical Records

#### Get All Medical Records
```bash
GET http://localhost:8080/api/medical-records
```

#### Get Medical Record by ID
```bash
GET http://localhost:8080/api/medical-records/1
```

#### Get Medical Records by Patient
```bash
GET http://localhost:8080/api/medical-records/patient/1
```

#### Get Medical Records by Doctor
```bash
GET http://localhost:8080/api/medical-records/doctor/1
```

#### Create Medical Record
```bash
POST http://localhost:8080/api/medical-records
Content-Type: application/json

{
  "patient": {
    "id": 1
  },
  "doctor": {
    "id": 1
  },
  "appointment": {
    "id": 1
  },
  "visitDate": "2024-12-20T10:00:00",
  "diagnosis": "Hypertension",
  "symptoms": "High blood pressure, occasional headaches",
  "treatment": "Prescribed medication and lifestyle changes",
  "prescription": "Lisinopril 10mg daily",
  "notes": "Patient advised to reduce salt intake"
}
```

#### Update Medical Record
```bash
PUT http://localhost:8080/api/medical-records/1
Content-Type: application/json

{
  "patient": {
    "id": 1
  },
  "doctor": {
    "id": 1
  },
  "visitDate": "2024-12-20T10:00:00",
  "diagnosis": "Hypertension - Controlled",
  "symptoms": "Blood pressure normalized",
  "treatment": "Continue medication",
  "prescription": "Lisinopril 10mg daily",
  "notes": "Patient responding well to treatment"
}
```

#### Delete Medical Record
```bash
DELETE http://localhost:8080/api/medical-records/1
```

---

## Testing Tools

### 1. Using Browser (GET requests only)
Simply open in your browser:
```
http://localhost:8080/api/patients
http://localhost:8080/api/doctors
http://localhost:8080/api/departments
```

### 2. Using cURL (Command Line)

#### GET Request
```bash
curl http://localhost:8080/api/patients
```

#### POST Request
```bash
curl -X POST http://localhost:8080/api/patients \
  -H "Content-Type: application/json" \
  -d "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"email\":\"john@email.com\",\"phoneNumber\":\"1234567890\",\"dateOfBirth\":\"1990-01-01\",\"gender\":\"Male\",\"status\":\"ACTIVE\"}"
```

#### PUT Request
```bash
curl -X PUT http://localhost:8080/api/patients/1 \
  -H "Content-Type: application/json" \
  -d "{\"firstName\":\"John\",\"lastName\":\"Updated\",\"email\":\"john@email.com\",\"phoneNumber\":\"1234567890\",\"status\":\"ACTIVE\"}"
```

#### DELETE Request
```bash
curl -X DELETE http://localhost:8080/api/patients/1
```

### 3. Using Postman

1. **Import Collection**: Create a new collection in Postman
2. **Set Base URL**: `http://localhost:8080`
3. **Add Requests**: Create requests for each endpoint
4. **Set Headers**: 
   - `Content-Type: application/json` (for POST/PUT)
5. **Add Body**: Use raw JSON for POST/PUT requests

### 4. Using PowerShell (Windows)

#### GET Request
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/patients" -Method Get
```

#### POST Request
```powershell
$body = @{
    firstName = "John"
    lastName = "Doe"
    email = "john@email.com"
    phoneNumber = "1234567890"
    dateOfBirth = "1990-01-01"
    gender = "Male"
    status = "ACTIVE"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/patients" -Method Post -Body $body -ContentType "application/json"
```

### 5. Using JavaScript (Fetch API)

```javascript
// GET Request
fetch('http://localhost:8080/api/patients')
  .then(response => response.json())
  .then(data => console.log(data));

// POST Request
fetch('http://localhost:8080/api/patients', {
  method: 'POST',
  headers: {
    'Content-Type': 'application/json',
  },
  body: JSON.stringify({
    firstName: "John",
    lastName: "Doe",
    email: "john@email.com",
    phoneNumber: "1234567890",
    dateOfBirth: "1990-01-01",
    gender: "Male",
    status: "ACTIVE"
  })
})
.then(response => response.json())
.then(data => console.log(data));
```

---

## Response Formats

### Success Response (200 OK)
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@email.com",
  ...
}
```

### Created Response (201 Created)
```json
{
  "id": 1,
  "firstName": "John",
  "lastName": "Doe",
  ...
}
```

### Error Response (400 Bad Request)
```json
{
  "error": "Patient with email 'john@email.com' already exists"
}
```

### Validation Error Response
```json
{
  "error": "Validation failed",
  "fieldErrors": {
    "email": "Email should be valid",
    "phoneNumber": "Phone number must be 10 digits"
  }
}
```

### Not Found Response (404)
```json
{
  "error": "Endpoint not found: /api/invalid",
  "message": "The requested endpoint does not exist. Please check the URL.",
  "availableEndpoints": {
    "departments": "/api/departments",
    "doctors": "/api/doctors",
    ...
  }
}
```

---

## Common Workflows

### 1. Complete Patient Registration Flow

1. **Create Patient**
   ```bash
   POST /api/patients
   ```

2. **Create Appointment**
   ```bash
   POST /api/appointments
   (Use patient ID from step 1)
   ```

3. **Create Medical Record** (after visit)
   ```bash
   POST /api/medical-records
   (Use patient ID and appointment ID)
   ```

### 2. Doctor Management Flow

1. **Create Department** (if needed)
   ```bash
   POST /api/departments
   ```

2. **Create Doctor**
   ```bash
   POST /api/doctors
   (Link to department from step 1)
   ```

3. **Get Available Doctors**
   ```bash
   GET /api/doctors/status/AVAILABLE
   ```

### 3. Appointment Management Flow

1. **Get Patient Appointments**
   ```bash
   GET /api/appointments/patient/{patientId}
   ```

2. **Update Appointment Status**
   ```bash
   PUT /api/appointments/{id}
   (Change status to CONFIRMED, COMPLETED, etc.)
   ```

3. **Get Appointments by Date Range**
   ```bash
   GET /api/appointments/date-range?start=...&end=...
   ```

---

## Tips & Best Practices

1. **Always check the root endpoint first** (`GET /`) to see available endpoints
2. **Use proper HTTP methods**: GET for retrieval, POST for creation, PUT for updates, DELETE for deletion
3. **Include Content-Type header** for POST/PUT requests: `Content-Type: application/json`
4. **Handle errors gracefully**: Check status codes and error messages
5. **Validate data** before sending (email format, phone number length, etc.)
6. **Use IDs from created resources** for relationships (e.g., use patient ID when creating appointments)

---

## Quick Test Sequence

Try this sequence to test the API:

1. `GET /` - Check API status
2. `GET /api/departments` - See existing departments
3. `GET /api/doctors` - See existing doctors
4. `GET /api/patients` - See existing patients (from DataInitializer)
5. `POST /api/patients` - Create a new patient
6. `GET /api/patients/{newId}` - Get the newly created patient
7. `PUT /api/patients/{newId}` - Update the patient
8. `DELETE /api/patients/{newId}` - Delete the patient (optional)

---

Happy Testing! 🚀

