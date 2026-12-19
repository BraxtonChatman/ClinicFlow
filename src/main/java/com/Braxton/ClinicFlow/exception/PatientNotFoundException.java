package com.Braxton.ClinicFlow.exception;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(Long id) {
        super("Could not find patient: " + id);
    }
}
