package com.example.hospital.service;

import com.example.hospital.dto.MedicalRecordResponse;
import com.example.hospital.exception.ResourceNotFoundException;
import com.example.hospital.repository.MedicalRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;

    public MedicalRecordService(MedicalRecordRepository medicalRecordRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public List<MedicalRecordResponse> getAll() {
        return medicalRecordRepository.findAll().stream().map(MedicalRecordResponse::from).toList();
    }

    public MedicalRecordResponse getById(Long id) {
        return medicalRecordRepository.findById(id)
                .map(MedicalRecordResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalRecord", id));
    }
}
