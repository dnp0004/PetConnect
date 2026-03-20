package com.petconnect.backend.Perfil.MedicalHistory.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "vaccines", schema = "public")
public class Vaccine {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_record_id")
    private MedicalRecord medicalRecord;

    @Column(name = "vaccine_name", nullable = false)
    private String vaccineName;

    @Column(name = "manufacturer")
    private String manufacturer;

    @Column(name = "lot_number")
    private String lotNumber;

    @Column(name = "next_due_date")
    private LocalDate nextDueDate;

    public Vaccine() {}

    // Getters and Setters
    public UUID getId() { return id; }
    public MedicalRecord getMedicalRecord() { return medicalRecord; }
    public String getVaccineName() { return vaccineName; }
    public String getManufacturer() { return manufacturer; }
    public String getLotNumber() { return lotNumber; }
    public LocalDate getNextDueDate() { return nextDueDate; }
}
