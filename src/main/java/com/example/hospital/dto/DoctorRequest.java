package com.example.hospital.dto;

import jakarta.validation.constraints.NotBlank;

public record DoctorRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank String specialization,
        String phone
) {
}
