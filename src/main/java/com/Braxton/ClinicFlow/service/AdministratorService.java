package com.Braxton.ClinicFlow.service;

import com.Braxton.ClinicFlow.model.Patient;
import com.Braxton.ClinicFlow.repository.AdministratorRepository;
import com.Braxton.ClinicFlow.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
public class AdministratorService {

    private final AdministratorRepository administratorRepository;
    private final PatientRepository patientRepository;

    public AdministratorService(AdministratorRepository administratorRepository, PatientRepository patientRepository) {
        this.administratorRepository = administratorRepository;
        this.patientRepository = patientRepository;
    }

    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }
}
