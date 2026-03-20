package com.petconnect.backend.Perfil.MedicalHistory.domain;

import com.petconnect.backend.Perfil.PetProfile.domain.PetProfile;
import com.petconnect.backend.Perfil.ClinicProfile.domain.ClinicProfile;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "medical_records", schema = "public")
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id")
    private PetProfile pet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "clinic_id")
    private ClinicProfile clinic;

    @Enumerated(EnumType.STRING)
    @Column(name = "record_type", nullable = false)
    private RecordType recordType;

    @Column(name = "date", nullable = false)
    private LocalDateTime date;

    @Column(name = "veterinarian_name")
    private String veterinarianName;

    @Column(name = "clinical_notes")
    private String clinicalNotes;

    @ElementCollection
    @CollectionTable(name = "medical_record_attachments", joinColumns = @JoinColumn(name = "medical_record_id"))
    @Column(name = "attachment_url")
    private List<String> attachmentsUrls;

    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vaccine> vaccines;

    public MedicalRecord() {
        this.date = LocalDateTime.now();
    }

    // Enums
    public enum RecordType {
        VACUNA, CIRUGIA, CONSULTA
    }

    // Getters
    public UUID getId() { return id; }
    public PetProfile getPet() { return pet; }
    public ClinicProfile getClinic() { return clinic; }
    public RecordType getRecordType() { return recordType; }
    public LocalDateTime getDate() { return date; }
    public String getVeterinarianName() { return veterinarianName; }
    public String getClinicalNotes() { return clinicalNotes; }
    public List<String> getAttachmentsUrls() { return attachmentsUrls; }
    public List<Vaccine> getVaccines() { return vaccines; }
}
