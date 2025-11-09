-- PostgreSQL Database Setup for Hospital Management System

-- Create database
CREATE DATABASE hospital_db;

-- Connect to the database
\c hospital_db;

-- The tables will be automatically created by Spring Boot JPA
-- But you can run this to create them manually if needed:

CREATE TABLE IF NOT EXISTS patients (
    id BIGSERIAL PRIMARY KEY,
    patient_type VARCHAR(31) NOT NULL,
    patient_name VARCHAR(255) NOT NULL,
    diagnosis VARCHAR(255),
    admission_date TIMESTAMP,
    discharge_date TIMESTAMP,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    
    -- InPatient specific fields
    room_number VARCHAR(50),
    bed_number VARCHAR(50),
    ward VARCHAR(100),
    
    -- OutPatient specific fields
    consultation_time TIMESTAMP,
    doctor_name VARCHAR(255),
    consultation_fee DECIMAL(10,2)
);

-- Insert sample data
INSERT INTO patients (patient_type, patient_name, diagnosis, admission_date, status, room_number, bed_number, ward) 
VALUES 
('INPATIENT', 'John Doe', 'Pneumonia', NOW(), 'ADMITTED', '101', 'A1', 'General Ward'),
('INPATIENT', 'Jane Smith', 'Appendicitis', NOW(), 'ADMITTED', '102', 'A2', 'Surgery Ward');

INSERT INTO patients (patient_type, patient_name, diagnosis, admission_date, status, consultation_time, doctor_name, consultation_fee) 
VALUES 
('OUTPATIENT', 'Bob Johnson', 'Flu', NOW(), 'CONSULTING', NOW(), 'Dr. Wilson', 50.00),
('OUTPATIENT', 'Alice Brown', 'Headache', NOW(), 'CONSULTING', NOW(), 'Dr. Davis', 30.00);