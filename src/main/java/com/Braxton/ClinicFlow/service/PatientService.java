package com.Braxton.ClinicFlow.service;

import com.Braxton.ClinicFlow.exception.PatientNotFoundException;
import com.Braxton.ClinicFlow.model.Patient;
import com.Braxton.ClinicFlow.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient getPatient(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException(id));
    }
}
