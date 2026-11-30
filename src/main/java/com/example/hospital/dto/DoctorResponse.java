package com.example.hospital.dto;

import com.example.hospital.entity.Doctor;

import java.util.List;

public record DoctorResponse(
        Long id,
        String firstName,
        String lastName,
        String specialization,
        String phone,
        List<PatientSummary> patients
) {
    public record PatientSummary(Long id, String fullName, String nationalId) {
    }

    public static DoctorResponse from(Doctor d) {
        List<PatientSummary> list = d.getPatients().stream()
                .map(p -> new PatientSummary(p.getId(), p.getFirstName() + " " + p.getLastName(), p.getNationalId()))
                .toList();
        return new DoctorResponse(d.getId(), d.getFirstName(), d.getLastName(),
                d.getSpecialization(), d.getPhone(), list);
    }
}
