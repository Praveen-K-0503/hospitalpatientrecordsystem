package com.hospital.repository;

import com.hospital.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    
    @Query("SELECT p FROM Patient p WHERE p.status = 'ACTIVE' OR p.status = 'ADMITTED' OR p.status = 'CONSULTING'")
    List<Patient> findActivePatients();
    
    @Query("SELECT p FROM Patient p WHERE p.status = 'DISCHARGED' OR p.status = 'CONSULTATION_COMPLETED'")
    List<Patient> findDischargedPatients();
    
    List<Patient> findByNameContainingIgnoreCase(String name);
}