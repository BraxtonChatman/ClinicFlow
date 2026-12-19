package com.Braxton.ClinicFlow.service;

import com.Braxton.ClinicFlow.model.Patient;
import com.Braxton.ClinicFlow.repository.AdministratorRepository;
import com.Braxton.ClinicFlow.repository.PatientRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;

@Service
public class AdministratorService {

    private final AdministratorRepository administratorRepository;
    private final PatientRepository patientRepository;

    public AdministratorService(AdministratorRepository administratorRepository, PatientRepository patientRepository) {
        this.administratorRepository = administratorRepository;
        this.patientRepository = patientRepository;
    }

    @Transactional
    public Patient addPatient(Patient patient) {

        if(patient == null) {
            throw new IllegalArgumentException("Patient is required");
        }

        if(patient.getFirstName() == null || patient.getFirstName().isBlank()) {
            throw new IllegalArgumentException("First name is required");
        }

        if(patient.getLastName() == null || patient.getLastName().isBlank()) {
            throw new IllegalArgumentException("Last name is required");
        }

        if(patient.getDateOfBirth() == null) {
            throw new IllegalArgumentException("Date of birth is required");
        }

        if (patient.getDateOfBirth().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date of birth cannot be in the future");
        }

        patient.setFirstName(patient.getFirstName().trim());
        patient.setLastName(patient.getLastName().trim());

        if (patient.getEmail() != null && !patient.getEmail().isBlank()) {
            String email = patient.getEmail()
                    .trim()
                    .toLowerCase(Locale.ROOT);

            if (patientRepository.existsByEmailIgnoreCase(email)) {
                throw new IllegalArgumentException("A patient with this email already exists");
            }

            patient.setEmail(email);
        } else {
            patient.setEmail(null);
        }

        patient.setActive(true);
        patient.setCreatedAt(LocalDateTime.now());
        
        return patientRepository.save(patient);
    }
}
