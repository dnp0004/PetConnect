package com.petconnect.backend.Perfil.PetProfile.domain;

import com.petconnect.backend.Perfil.UserProfile.domain.UserProfile;
import com.petconnect.backend.Perfil.MedicalHistory.domain.MedicalRecord;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "pets", schema = "public")
public class PetProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private UserProfile owner;

    @Column(name = "name")
    private String name;

    @Column(name = "species")
    private String species;

    @Column(name = "breed")
    private String breed;

    @Column(name = "sex")
    private String sex;

    @Column(name = "color")
    private String color;

    @Column(name = "weight")
    private Double weight;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(name = "notes")
    private String notes;

    @Column(name = "nfc")
    private String nfc;

    @Column(name = "contact_email")
    private String contactEmail;

    @Column(name = "contact_phone")
    private String contactPhone;

    @OneToMany(mappedBy = "pet", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MedicalRecord> medicalRecords;

    public PetProfile() {}

    // Getters and Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public UserProfile getOwner() { return owner; }
    public void setOwner(UserProfile owner) { this.owner = owner; }
    public String getName() { return name; }
    public String getPhotoUrl() { return photoUrl; }
    public String getContactEmail() { return contactEmail; }
    public String getContactPhone() { return contactPhone; }
    public List<MedicalRecord> getMedicalRecords() { return medicalRecords; }
}
