package com.example.hospital.controller;

import com.example.hospital.dto.MedicalRecordResponse;
import com.example.hospital.service.MedicalRecordService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/medical-records")
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    @GetMapping
    public List<MedicalRecordResponse> getAll() {
        return medicalRecordService.getAll();
    }

    @GetMapping("/{id}")
    public MedicalRecordResponse getById(@PathVariable Long id) {
        return medicalRecordService.getById(id);
    }
}
