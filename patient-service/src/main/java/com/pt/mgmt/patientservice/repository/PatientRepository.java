package com.pt.mgmt.patientservice.repository;

import com.pt.mgmt.patientservice.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PatientRepository extends JpaRepository<Patient, UUID> {

    boolean existsByEmail(String email);
    boolean existsByEmailAndPatientIdNot(String userName,UUID id);
}
