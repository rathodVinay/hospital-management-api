# Troubleshooting Guide

## Common Issues and Solutions

### 1. PostgreSQL Connection Errors

**Error**: `Connection refused` or `FATAL: password authentication failed`

**Solutions**:
- Verify PostgreSQL is running:
  ```bash
  # Windows
  Get-Service postgresql*
  
  # Or check if port 5432 is listening
  netstat -an | findstr 5432
  ```

- Verify database exists:
  ```sql
  -- Connect to PostgreSQL
  psql -U postgres
  
  -- Check if database exists
  \l
  
  -- Create if it doesn't exist
  CREATE DATABASE hospitaldb;
  ```

- Verify credentials in `application.properties`:
  - Username: `postgres`
  - Password: `Vinayak@123` (your current password)
  - Database: `hospitaldb`
  - Port: `5432`

- If password contains special characters, ensure it's properly escaped in the properties file

### 2. Database Table Creation Issues

**Error**: `relation "departments" does not exist`

**Solution**:
- Ensure `spring.jpa.hibernate.ddl-auto=update` is set in `application.properties`
- The application will automatically create tables on first run
- Check PostgreSQL logs for any DDL errors

### 3. Port Already in Use

**Error**: `Port 8080 is already in use`

**Solution**:
- Change port in `application.properties`:
  ```properties
  server.port=8081
  ```
- Or stop the process using port 8080

### 4. Null Safety Warnings

**Issue**: IDE shows null safety warnings

**Note**: These are warnings, not errors. The code compiles and runs successfully. The warnings are from static analysis and can be safely ignored, or you can add `@NonNull` annotations if desired.

### 5. Data Initialization Issues

**Issue**: Sample data not being created

**Solution**:
- Check if `DataInitializer` is running (look for "Sample data initialized successfully!" in logs)
- Verify database connection is working
- Check if tables exist before data initialization

## Testing Database Connection

You can test the PostgreSQL connection manually:

```bash
# Using psql
psql -U postgres -d hospitaldb -h localhost -p 5432

# Or using connection string
psql "postgresql://postgres:Vinayak@123@localhost:5432/hospitaldb"
```

## Verifying Application Startup

1. Check application logs for:
   - "Started HosptialLearningApplication"
   - "Sample data initialized successfully!"
   - Any error messages

2. Test API endpoints:
   - `GET http://localhost:8080/` - Should return API info
   - `GET http://localhost:8080/api/patients` - Should return patients list

## Common PostgreSQL Commands

```sql
-- Connect to database
\c hospitaldb

-- List all tables
\dt

-- Check table structure
\d departments
\d patients
\d doctors
\d appointments
\d medical_records

-- Count records
SELECT COUNT(*) FROM patients;
SELECT COUNT(*) FROM doctors;
SELECT COUNT(*) FROM departments;
```

