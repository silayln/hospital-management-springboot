package com.example.hospital.dto;

import com.example.hospital.entity.Doctor;
import com.example.hospital.entity.Patient;

import java.time.LocalDate;

public record PatientResponse(
        Long id,
        String firstName,
        String lastName,
        String nationalId,
        LocalDate birthDate,
        String gender,
        Long doctorId,
        String doctorName,
        MedicalRecordResponse medicalRecord
) {
    public static PatientResponse from(Patient p) {
        Doctor d = p.getDoctor();
        return new PatientResponse(
                p.getId(), p.getFirstName(), p.getLastName(), p.getNationalId(),
                p.getBirthDate(), p.getGender(),
                d != null ? d.getId() : null,
                d != null ? "Dr. " + d.getFirstName() + " " + d.getLastName() : null,
                p.getMedicalRecord() != null ? MedicalRecordResponse.from(p.getMedicalRecord()) : null
        );
    }
}
