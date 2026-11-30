package com.example.hospital.dto;

public record MedicalRecordRequest(
        String bloodType,
        String allergies,
        String chronicDiseases,
        String notes
) {
}
