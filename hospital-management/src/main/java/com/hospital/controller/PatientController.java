package com.hospital.controller;

import com.hospital.model.Patient;
import com.hospital.model.InPatient;
import com.hospital.model.OutPatient;
import com.hospital.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/patients")
@CrossOrigin(origins = "*")
public class PatientController {
    
    @Autowired
    private PatientService patientService;
    
    @PostMapping("/inpatient")
    public ResponseEntity<Patient> addInPatient(@RequestBody InPatient patient) {
        Patient savedPatient = patientService.savePatient(patient);
        return ResponseEntity.ok(savedPatient);
    }
    
    @PostMapping("/outpatient")
    public ResponseEntity<Patient> addOutPatient(@RequestBody OutPatient patient) {
        Patient savedPatient = patientService.savePatient(patient);
        return ResponseEntity.ok(savedPatient);
    }
    
    @GetMapping
    public ResponseEntity<List<Patient>> getAllPatients() {
        return ResponseEntity.ok(patientService.getAllPatients());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable Long id) {
        Optional<Patient> patient = patientService.getPatientById(id);
        return patient.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/{id}/discharge")
    public ResponseEntity<Patient> dischargePatient(@PathVariable Long id) {
        Patient patient = patientService.dischargePatient(id);
        return patient != null ? ResponseEntity.ok(patient) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<Patient>> getActivePatients() {
        return ResponseEntity.ok(patientService.getActivePatients());
    }
    
    @GetMapping("/discharged")
    public ResponseEntity<List<Patient>> getDischargedPatients() {
        return ResponseEntity.ok(patientService.getDischargedPatients());
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Patient>> searchPatients(@RequestParam String name) {
        return ResponseEntity.ok(patientService.searchPatients(name));
    }
    
    @GetMapping("/report")
    public ResponseEntity<String> generateReport() {
        return ResponseEntity.ok(patientService.generateReport());
    }
}