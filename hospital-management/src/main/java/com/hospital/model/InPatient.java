package com.hospital.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@DiscriminatorValue("INPATIENT")
public class InPatient extends Patient {
    
    @Column(name = "room_number")
    private String roomNumber;
    
    @Column(name = "bed_number")
    private String bedNumber;
    
    @Column(name = "ward")
    private String ward;

    // Encapsulation - Getters and Setters
    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }
    
    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }
    
    public String getWard() { return ward; }
    public void setWard(String ward) { this.ward = ward; }

    // Implementation of abstract methods
    @Override
    public void admit() {
        setAdmissionDate(LocalDateTime.now());
        setStatus("ADMITTED");
    }

    @Override
    public void discharge() {
        setDischargeDate(LocalDateTime.now());
        setStatus("DISCHARGED");
    }

    // Polymorphism - Override displayRecord for InPatient specific details
    @Override
    public String displayRecord() {
        return String.format(
            "InPatient Record - ID: %d, Name: %s, Diagnosis: %s, Room: %s, Bed: %s, Ward: %s, Status: %s",
            getId(), getName(), getDiagnosis(), roomNumber, bedNumber, ward, getStatus()
        );
    }
}