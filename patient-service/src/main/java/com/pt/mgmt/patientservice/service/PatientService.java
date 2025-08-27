package com.pt.mgmt.patientservice.service;

import billing.BillingResponse;
import com.pt.mgmt.patientservice.dto.PatientRequestDTO;
import com.pt.mgmt.patientservice.dto.PatientResponseDTO;
import com.pt.mgmt.patientservice.exception.EmailAlreayExistException;
import com.pt.mgmt.patientservice.exception.PatientNotFoundException;
import com.pt.mgmt.patientservice.grpc.BillingServiceGrpcClient;
import com.pt.mgmt.patientservice.kafka.KafkaProducer;
import com.pt.mgmt.patientservice.mapper.PatientMapper;
import com.pt.mgmt.patientservice.model.Patient;
import com.pt.mgmt.patientservice.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    private final KafkaProducer kafkaProducer;
    PatientRepository patientRepository;

    private final BillingServiceGrpcClient billingServiceGrpcClient;

    public PatientService(PatientRepository patientRepository, BillingServiceGrpcClient billingServiceGrpcClient, KafkaProducer kafkaProducer) {
        this.patientRepository = patientRepository;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
        this.kafkaProducer = kafkaProducer;
    }

    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = patientRepository.findAll();
        return patients.stream().map(PatientMapper::toPatientResponseDTO).toList();
    }

    public PatientResponseDTO addPatient(PatientRequestDTO patientRequestDTO) {
        if (patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreayExistException("A patient with this email already exists " + patientRequestDTO.getEmail());
        }
        Patient patient = patientRepository.save(PatientMapper.toPatient(patientRequestDTO));
        billingServiceGrpcClient.createBillingAccount(patient.getPatientId().toString(), patient.getName(), patient.getEmail());

        kafkaProducer.sendEvent(patient);
        return PatientMapper.toPatientResponseDTO(patient);
    }

    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO) {
        Patient patient = patientRepository.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + id));
        if (patientRepository.existsByEmailAndPatientIdNot(patientRequestDTO.getEmail(), id)) {
            throw new EmailAlreayExistException("A patient with this email already exists " + patientRequestDTO.getEmail());
        }
        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        Patient updatedPatient = patientRepository.save(patient);
        return PatientMapper.toPatientResponseDTO(updatedPatient);
    }

    public void deletePatient(UUID id) {
        patientRepository.deleteById(id);
    }


}
