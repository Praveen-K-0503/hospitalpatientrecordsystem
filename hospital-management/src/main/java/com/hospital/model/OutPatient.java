package com.hospital.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@DiscriminatorValue("OUTPATIENT")
public class OutPatient extends Patient {
    
    @Column(name = "consultation_time")
    private LocalDateTime consultationTime;
    
    @Column(name = "doctor_name")
    private String doctorName;
    
    @Column(name = "consultation_fee")
    private Double consultationFee;

    // Encapsulation - Getters and Setters
    public LocalDateTime getConsultationTime() { return consultationTime; }
    public void setConsultationTime(LocalDateTime consultationTime) { this.consultationTime = consultationTime; }
    
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    
    public Double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(Double consultationFee) { this.consultationFee = consultationFee; }

    // Implementation of abstract methods
    @Override
    public void admit() {
        setAdmissionDate(LocalDateTime.now());
        setConsultationTime(LocalDateTime.now());
        setStatus("CONSULTING");
    }

    @Override
    public void discharge() {
        setDischargeDate(LocalDateTime.now());
        setStatus("CONSULTATION_COMPLETED");
    }

    // Polymorphism - Override displayRecord for OutPatient specific details
    @Override
    public String displayRecord() {
        return String.format(
            "OutPatient Record - ID: %d, Name: %s, Diagnosis: %s, Doctor: %s, Consultation Fee: %.2f, Status: %s",
            getId(), getName(), getDiagnosis(), doctorName, consultationFee, getStatus()
        );
    }
}