package com.example.hospital.dto;

import com.example.hospital.entity.MedicalRecord;

public record MedicalRecordResponse(
        Long id,
        String bloodType,
        String allergies,
        String chronicDiseases,
        String notes,
        Long patientId
) {
    public static MedicalRecordResponse from(MedicalRecord r) {
        return new MedicalRecordResponse(r.getId(), r.getBloodType(), r.getAllergies(),
                r.getChronicDiseases(), r.getNotes(),
                r.getPatient() != null ? r.getPatient().getId() : null);
    }
}
