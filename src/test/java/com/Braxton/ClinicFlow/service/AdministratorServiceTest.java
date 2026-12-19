package com.Braxton.ClinicFlow.service;

import com.Braxton.ClinicFlow.model.Patient;
import com.Braxton.ClinicFlow.repository.PatientRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AdministratorServiceTest {

    @Mock
    private PatientRepository patientRepository;

    @InjectMocks
    private AdministratorService administratorService;

    @Test
    void addPatient_rejectsDuplicateEmail() {

        Patient patient = new Patient();
        patient.setFirstName("John");
        patient.setLastName("Smith");
        patient.setDateOfBirth(LocalDate.of(1990, 5, 15));
        patient.setEmail("john@example.com");

        when(patientRepository.existsByEmailIgnoreCase(
                "john@example.com"))
                .thenReturn(true);

        assertThrows(
                IllegalArgumentException.class,
                () -> administratorService.addPatient(patient)
        );

        verify(patientRepository, never()).save(any(Patient.class));
    }
}
