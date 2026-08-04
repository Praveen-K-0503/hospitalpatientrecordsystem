Hospital Patient Record System
Project Overview
A comprehensive hospital management system demonstrating all four OOP principles:

Encapsulation: Private fields with getters/setters
Abstraction: Abstract Patient class with abstract methods
Inheritance: InPatient and OutPatient extend Patient
Polymorphism: Overridden displayRecord() methods
Technology Stack
Backend: Spring Boot, JPA/Hibernate
Database: PostgreSQL
Frontend: HTML, CSS, JavaScript
Build Tool: Maven
Setup Instructions
1. Database Setup
Install PostgreSQL and pgAdmin
Create database hospital_db
Update credentials in application.properties
Run database-setup.sql for sample data (optional)
2. Import in STS
Open Spring Tool Suite
File → Import → Existing Maven Projects
Browse to project folder
Import the project
3. Run Application
Right-click on HospitalManagementApplication.java
Run As → Spring Boot App
Access frontend at http://localhost:8080
Features
Add InPatients with room/bed details
Add OutPatients with consultation details
View all/active/discharged patients
Search patients by name
Discharge patients
Generate comprehensive reports
OOP Implementation
Patient: Abstract base class
InPatient: Inherits from Patient, room-specific details
OutPatient: Inherits from Patient, consultation-specific details
Polymorphism: Different displayRecord() implementations
API Endpoints
POST /api/patients/inpatient - Add InPatient
POST /api/patients/outpatient - Add OutPatient
GET /api/patients - Get all patients
GET /api/patients/active - Get active patients
GET /api/patients/discharged - Get discharged patients
PUT /api/patients/{id}/discharge - Discharge patient
GET /api/patients/search?name= - Search patients
GET /api/patients/report - Generate report
