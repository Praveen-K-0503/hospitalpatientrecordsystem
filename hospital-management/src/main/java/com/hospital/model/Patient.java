package com.hospital.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "patients")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "patient_type")
public abstract class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "patient_name")
    private String name;
    
    @Column(name = "diagnosis")
    private String diagnosis;
    
    @Column(name = "admission_date")
    private LocalDateTime admissionDate;
    
    @Column(name = "discharge_date")
    private LocalDateTime dischargeDate;
    
    @Column(name = "status")
    private String status = "ACTIVE";

    // Encapsulation - Private fields with getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    
    public LocalDateTime getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDateTime admissionDate) { this.admissionDate = admissionDate; }
    
    public LocalDateTime getDischargeDate() { return dischargeDate; }
    public void setDischargeDate(LocalDateTime dischargeDate) { this.dischargeDate = dischargeDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    // Abstraction - Abstract methods
    public abstract void admit();
    public abstract void discharge();
    public abstract String displayRecord();
}