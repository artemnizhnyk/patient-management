package com.artemnizhnyk.patientservice.dto;

import java.time.LocalDate;

public record PatientResponseDto(

        String name,
        String email,
        String address,
        LocalDate dateOfBirth
) {
}