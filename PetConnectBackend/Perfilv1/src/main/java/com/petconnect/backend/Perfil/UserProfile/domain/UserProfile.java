package com.petconnect.backend.Perfil.UserProfile.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "users", schema = "public")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "email")
    private String email;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "phone")
    private String phone;

    @Column(name = "secondary_email")
    private String secondaryEmail;

    @Column(name = "nfc_tag_id")
    private UUID nfcTagId;

    @Column(name = "role")
    private String role;

    @Column(name = "photo_url")
    private String photoUrl;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Expansion campos
    @Column(name = "dni_nie")
    private String dniNie;

    @Column(name = "is_dni_verified")
    private Boolean isDniVerified;

    @Column(name = "address")
    private String address;

    // Default constructor for JPA
    public UserProfile() {}

    // Getters and Setters

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getEmail() { return email; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getRole() { return role; }
    public String getPhotoUrl() { return photoUrl; }
    public Boolean getIsDniVerified() { return isDniVerified; }
    
    public void setIsDniVerified(Boolean isDniVerified) { this.isDniVerified = isDniVerified; }
    public void setDniNie(String dniNie) { this.dniNie = dniNie; }
    public String getDniNie() { return dniNie; }
}
