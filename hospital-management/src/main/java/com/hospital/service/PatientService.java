package com.hospital.service;

import com.hospital.model.Patient;
import com.hospital.model.InPatient;
import com.hospital.model.OutPatient;
import com.hospital.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    public Patient savePatient(Patient patient) {
        patient.admit();
        return patientRepository.save(patient);
    }
    
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }
    
    public Patient dischargePatient(Long id) {
        Optional<Patient> patient = patientRepository.findById(id);
        if (patient.isPresent()) {
            Patient p = patient.get();
            p.discharge();
            return patientRepository.save(p);
        }
        return null;
    }
    
    public List<Patient> getActivePatients() {
        return patientRepository.findActivePatients();
    }
    
    public List<Patient> getDischargedPatients() {
        return patientRepository.findDischargedPatients();
    }
    
    public List<Patient> searchPatients(String name) {
        return patientRepository.findByNameContainingIgnoreCase(name);
    }
    
    public String generateReport() {
        List<Patient> allPatients = getAllPatients();
        StringBuilder report = new StringBuilder();
        report.append("Hospital Patient Report\n");
        report.append("======================\n");
        
        for (Patient patient : allPatients) {
            report.append(patient.displayRecord()).append("\n");
        }
        
        return report.toString();
    }
}