package com.example.hospital.entity;

import jakarta.persistence.*;

/**
 * Each medical record belongs to exactly one patient (One-to-One).
 */
@Entity
@Table(name = "medical_records")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bloodType;

    private String allergies;

    private String chronicDiseases;

    @Column(length = 1000)
    private String notes;

    // ONE-TO-ONE (inverse side)
    @OneToOne(mappedBy = "medicalRecord")
    private Patient patient;

    public MedicalRecord() {
    }

    public MedicalRecord(String bloodType, String allergies, String chronicDiseases, String notes) {
        this.bloodType = bloodType;
        this.allergies = allergies;
        this.chronicDiseases = chronicDiseases;
        this.notes = notes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }
    public String getAllergies() { return allergies; }
    public void setAllergies(String allergies) { this.allergies = allergies; }
    public String getChronicDiseases() { return chronicDiseases; }
    public void setChronicDiseases(String chronicDiseases) { this.chronicDiseases = chronicDiseases; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
}
