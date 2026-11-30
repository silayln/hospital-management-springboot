package com.example.hospital.config;

import com.example.hospital.entity.Doctor;
import com.example.hospital.entity.MedicalRecord;
import com.example.hospital.entity.Patient;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

/**
 * Inserts sample data on startup so the API can be tested right away.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final DoctorRepository doctorRepository;

    public DataLoader(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        Doctor cardiologist = new Doctor("Ahmet", "Yilmaz", "Cardiology", "0532 111 22 33");
        Doctor neurologist = new Doctor("Ayse", "Demir", "Neurology", "0533 444 55 66");
        Doctor pediatrician = new Doctor("Mehmet", "Kaya", "Pediatrics", "0535 777 88 99");

        Patient p1 = new Patient("Ali", "Celik", "12345678901", LocalDate.of(1985, 3, 12), "Male");
        p1.assignMedicalRecord(new MedicalRecord("A+", "Penicillin", "Hypertension", "Regular blood pressure checks"));

        Patient p2 = new Patient("Zeynep", "Arslan", "23456789012", LocalDate.of(1992, 7, 25), "Female");
        p2.assignMedicalRecord(new MedicalRecord("0-", "None", "None", "Annual check-up"));

        Patient p3 = new Patient("Can", "Ozturk", "34567890123", LocalDate.of(1978, 11, 2), "Male");
        p3.assignMedicalRecord(new MedicalRecord("B+", "Pollen", "Migraine", "MRI scheduled"));

        Patient p4 = new Patient("Elif", "Sahin", "45678901234", LocalDate.of(2018, 5, 9), "Female");
        p4.assignMedicalRecord(new MedicalRecord("AB+", "Peanuts", "Asthma", "Uses inhaler when needed"));

        cardiologist.addPatient(p1);
        cardiologist.addPatient(p2);
        neurologist.addPatient(p3);
        pediatrician.addPatient(p4);

        // cascade = ALL saves patients and their medical records too
        doctorRepository.save(cardiologist);
        doctorRepository.save(neurologist);
        doctorRepository.save(pediatrician);
    }
}
