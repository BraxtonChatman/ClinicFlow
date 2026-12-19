package com.Braxton.ClinicFlow.controller;

import com.Braxton.ClinicFlow.model.Patient;
import com.Braxton.ClinicFlow.service.AdministratorService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(AdministratorController.class)
public class AdministratorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AdministratorService administratorService;

    @Test
    void addPatient_returnsPatient() throws Exception {
        Patient patient = new Patient();
        patient.setFirstName("John");
        patient.setLastName("Smith");

        when(administratorService.addPatient(any(Patient.class)))
                .thenReturn(patient);

        mockMvc.perform(post("/api/admin/patients")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                            "firstName": "John",
                            "lastName": "Smith",
                            "dateOfBirth": "1990-05-15",
                            "email": "john@example.com",
                            "phone": "555-123-4567",
                            "address": "123 Main Street"
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(
                        MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.lastName").value("Smith"));

    }

}
