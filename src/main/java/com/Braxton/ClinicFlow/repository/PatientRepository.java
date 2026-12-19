package com.Braxton.ClinicFlow.repository;

import com.Braxton.ClinicFlow.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    boolean existsByEmailIgnoreCase(String email);
}
