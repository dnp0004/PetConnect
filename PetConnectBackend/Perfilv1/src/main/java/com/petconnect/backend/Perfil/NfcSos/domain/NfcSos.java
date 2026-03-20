package com.petconnect.backend.Perfil.NfcSos.domain;

import com.petconnect.backend.Perfil.PetProfile.domain.PetProfile;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "nfc_tags", schema = "public")
public class NfcSos {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "tag_identifier", unique = true, nullable = false)
    private String tagIdentifier;

    @Column(name = "status") // PERDIDO o ACTIVO
    private String status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id")
    private PetProfile pet;

    @Column(name = "pet_name")
    private String petName;

    @Column(name = "contact")
    private String contact;

    @Column(name = "email")
    private String email;

    @Column(name = "phone")
    private String phone;
    
    @Column(name = "show_medical_records")
    private Boolean showMedicalRecords;

    @Column(name = "show_owner_phone")
    private Boolean showOwnerPhone;

    public NfcSos() {}

    // Getters and Setters
    public UUID getId() { return id; }
    public String getTagIdentifier() { return tagIdentifier; }
    public String getStatus() { return status; }
    public PetProfile getPet() { return pet; }
    public String getPetName() { return petName; }
    public String getContact() { return contact; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Boolean getShowMedicalRecords() { return showMedicalRecords; }
    public Boolean getShowOwnerPhone() { return showOwnerPhone; }
}
