package com.example.hospital.service;

import com.example.hospital.dto.DoctorRequest;
import com.example.hospital.dto.DoctorResponse;
import com.example.hospital.entity.Doctor;
import com.example.hospital.exception.ResourceNotFoundException;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Transactional(readOnly = true)
    public List<DoctorResponse> getAll(String specialization) {
        List<Doctor> doctors = (specialization == null || specialization.isBlank())
                ? doctorRepository.findAll()
                : doctorRepository.findBySpecializationIgnoreCase(specialization);
        return doctors.stream().map(DoctorResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public DoctorResponse getById(Long id) {
        return DoctorResponse.from(findEntity(id));
    }

    public DoctorResponse create(DoctorRequest req) {
        Doctor doctor = new Doctor(req.firstName(), req.lastName(), req.specialization(), req.phone());
        return DoctorResponse.from(doctorRepository.save(doctor));
    }

    public DoctorResponse update(Long id, DoctorRequest req) {
        Doctor doctor = findEntity(id);
        doctor.setFirstName(req.firstName());
        doctor.setLastName(req.lastName());
        doctor.setSpecialization(req.specialization());
        doctor.setPhone(req.phone());
        return DoctorResponse.from(doctor);
    }

    public void delete(Long id) {
        doctorRepository.delete(findEntity(id));
    }

    Doctor findEntity(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", id));
    }
}
