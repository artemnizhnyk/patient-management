package com.artemnizhnyk.patientservice.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record PatientRequestDto(

        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name cannot exceed 100 characters")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        String email,

        @NotBlank(message = "Address is required")
        String address,

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth should be in the past")
        LocalDate dateOfBirth,

        @NotNull(message = "Registered date is required")
        @FutureOrPresent(message = "Registered date should be today or in the future")
        LocalDate registeredDate
) {
}
