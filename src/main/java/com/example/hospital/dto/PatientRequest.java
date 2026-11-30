package com.example.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record PatientRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank @Pattern(regexp = "\\d{11}", message = "National ID must be 11 digits") String nationalId,
        LocalDate birthDate,
        String gender,
        Long doctorId
) {
}
