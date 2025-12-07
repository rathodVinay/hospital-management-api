# Quick API Test Script for PowerShell
# Run this script to test the Hospital Management System API

$baseUrl = "http://localhost:8080"

Write-Host "=== Hospital Management System API Test ===" -ForegroundColor Green
Write-Host ""

# Test 1: Check API Status
Write-Host "1. Testing API Status..." -ForegroundColor Yellow
try {
    $response = Invoke-RestMethod -Uri "$baseUrl/" -Method Get
    Write-Host "✓ API is running!" -ForegroundColor Green
    Write-Host "  Message: $($response.message)" -ForegroundColor Cyan
    Write-Host "  Version: $($response.version)" -ForegroundColor Cyan
    Write-Host ""
} catch {
    Write-Host "✗ API is not accessible. Make sure the application is running." -ForegroundColor Red
    exit
}

# Test 2: Get All Patients
Write-Host "2. Getting all patients..." -ForegroundColor Yellow
try {
    $patients = Invoke-RestMethod -Uri "$baseUrl/api/patients" -Method Get
    Write-Host "✓ Found $($patients.Count) patient(s)" -ForegroundColor Green
    if ($patients.Count -gt 0) {
        Write-Host "  First patient: $($patients[0].firstName) $($patients[0].lastName)" -ForegroundColor Cyan
    }
    Write-Host ""
} catch {
    Write-Host "✗ Error getting patients: $_" -ForegroundColor Red
    Write-Host ""
}

# Test 3: Get All Doctors
Write-Host "3. Getting all doctors..." -ForegroundColor Yellow
try {
    $doctors = Invoke-RestMethod -Uri "$baseUrl/api/doctors" -Method Get
    Write-Host "✓ Found $($doctors.Count) doctor(s)" -ForegroundColor Green
    if ($doctors.Count -gt 0) {
        Write-Host "  First doctor: $($doctors[0].firstName) $($doctors[0].lastName) - $($doctors[0].specialization)" -ForegroundColor Cyan
    }
    Write-Host ""
} catch {
    Write-Host "✗ Error getting doctors: $_" -ForegroundColor Red
    Write-Host ""
}

# Test 4: Get All Departments
Write-Host "4. Getting all departments..." -ForegroundColor Yellow
try {
    $departments = Invoke-RestMethod -Uri "$baseUrl/api/departments" -Method Get
    Write-Host "✓ Found $($departments.Count) department(s)" -ForegroundColor Green
    if ($departments.Count -gt 0) {
        Write-Host "  First department: $($departments[0].name)" -ForegroundColor Cyan
    }
    Write-Host ""
} catch {
    Write-Host "✗ Error getting departments: $_" -ForegroundColor Red
    Write-Host ""
}

# Test 5: Create a New Patient
Write-Host "5. Creating a new patient..." -ForegroundColor Yellow
$newPatient = @{
    firstName = "Test"
    lastName = "User"
    email = "test.user@example.com"
    phoneNumber = "1234567890"
    dateOfBirth = "1990-01-01"
    gender = "Male"
    address = "123 Test Street"
    bloodGroup = "O+"
    status = "ACTIVE"
} | ConvertTo-Json

try {
    $createdPatient = Invoke-RestMethod -Uri "$baseUrl/api/patients" -Method Post -Body $newPatient -ContentType "application/json"
    Write-Host "✓ Patient created successfully!" -ForegroundColor Green
    Write-Host "  ID: $($createdPatient.id)" -ForegroundColor Cyan
    Write-Host "  Name: $($createdPatient.firstName) $($createdPatient.lastName)" -ForegroundColor Cyan
    Write-Host "  Email: $($createdPatient.email)" -ForegroundColor Cyan
    Write-Host ""
    
    # Test 6: Get the created patient
    Write-Host "6. Getting the created patient by ID..." -ForegroundColor Yellow
    $retrievedPatient = Invoke-RestMethod -Uri "$baseUrl/api/patients/$($createdPatient.id)" -Method Get
    Write-Host "✓ Patient retrieved successfully!" -ForegroundColor Green
    Write-Host "  Name: $($retrievedPatient.firstName) $($retrievedPatient.lastName)" -ForegroundColor Cyan
    Write-Host ""
} catch {
    Write-Host "✗ Error creating patient: $_" -ForegroundColor Red
    Write-Host ""
}

Write-Host "=== Test Complete ===" -ForegroundColor Green
Write-Host ""
Write-Host "For more examples, see API_GUIDE.md" -ForegroundColor Cyan

