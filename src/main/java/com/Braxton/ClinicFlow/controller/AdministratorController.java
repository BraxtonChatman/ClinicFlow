package com.Braxton.ClinicFlow.controller;

import com.Braxton.ClinicFlow.model.Patient;
import com.Braxton.ClinicFlow.service.AdministratorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdministratorController {

    private final AdministratorService administratorService;

    public AdministratorController(AdministratorService administratorService) {
        this.administratorService = administratorService;
    }

    @PostMapping("/patients")
    public Patient addPatient(@RequestBody Patient patient) {
        return administratorService.addPatient(patient);
    }

}
