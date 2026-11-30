package com.example.hospital.service;

import com.example.hospital.dto.MedicalRecordRequest;
import com.example.hospital.dto.PatientRequest;
import com.example.hospital.dto.PatientResponse;
import com.example.hospital.entity.Doctor;
import com.example.hospital.entity.MedicalRecord;
import com.example.hospital.entity.Patient;
import com.example.hospital.exception.BadRequestException;
import com.example.hospital.exception.ResourceNotFoundException;
import com.example.hospital.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;
    private final DoctorService doctorService;

    public PatientService(PatientRepository patientRepository, DoctorService doctorService) {
        this.patientRepository = patientRepository;
        this.doctorService = doctorService;
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> getAll() {
        return patientRepository.findAll().stream().map(PatientResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public PatientResponse getById(Long id) {
        return PatientResponse.from(findEntity(id));
    }

    @Transactional(readOnly = true)
    public List<PatientResponse> getByDoctor(Long doctorId) {
        doctorService.findEntity(doctorId); // throws 404 if doctor does not exist
        return patientRepository.findByDoctorId(doctorId).stream().map(PatientResponse::from).toList();
    }

    public PatientResponse create(PatientRequest req) {
        if (patientRepository.existsByNationalId(req.nationalId())) {
            throw new BadRequestException("A patient with national ID " + req.nationalId() + " already exists");
        }
        Patient patient = new Patient(req.firstName(), req.lastName(), req.nationalId(),
                req.birthDate(), req.gender());
        if (req.doctorId() != null) {
            doctorService.findEntity(req.doctorId()).addPatient(patient);
        }
        return PatientResponse.from(patientRepository.save(patient));
    }

    public PatientResponse update(Long id, PatientRequest req) {
        Patient patient = findEntity(id);
        patient.setFirstName(req.firstName());
        patient.setLastName(req.lastName());
        patient.setBirthDate(req.birthDate());
        patient.setGender(req.gender());
        if (!patient.getNationalId().equals(req.nationalId())) {
            if (patientRepository.existsByNationalId(req.nationalId())) {
                throw new BadRequestException("A patient with national ID " + req.nationalId() + " already exists");
            }
            patient.setNationalId(req.nationalId());
        }
        if (req.doctorId() != null) {
            assignDoctor(patient, req.doctorId());
        }
        return PatientResponse.from(patient);
    }

    /** Moves a patient to another doctor (Many-to-One relationship). */
    public PatientResponse changeDoctor(Long patientId, Long doctorId) {
        Patient patient = findEntity(patientId);
        assignDoctor(patient, doctorId);
        return PatientResponse.from(patient);
    }

    /** Creates or replaces the patient's medical record (One-to-One relationship). */
    public PatientResponse saveMedicalRecord(Long patientId, MedicalRecordRequest req) {
        Patient patient = findEntity(patientId);
        MedicalRecord record = patient.getMedicalRecord();
        if (record == null) {
            record = new MedicalRecord();
            patient.assignMedicalRecord(record);
        }
        record.setBloodType(req.bloodType());
        record.setAllergies(req.allergies());
        record.setChronicDiseases(req.chronicDiseases());
        record.setNotes(req.notes());
        return PatientResponse.from(patientRepository.save(patient));
    }

    public void delete(Long id) {
        Patient patient = findEntity(id);
        if (patient.getDoctor() != null) {
            patient.getDoctor().removePatient(patient);
        }
        patientRepository.delete(patient);
    }

    private void assignDoctor(Patient patient, Long doctorId) {
        Doctor newDoctor = doctorService.findEntity(doctorId);
        if (patient.getDoctor() != null) {
            patient.getDoctor().removePatient(patient);
        }
        newDoctor.addPatient(patient);
    }

    Patient findEntity(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", id));
    }
}
