package com.petconnect.backend.Perfil.ClinicProfile.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "clinics", schema = "public")
public class ClinicProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "cif", unique = true, nullable = false)
    private String cif;

    @Column(name = "business_name", nullable = false)
    private String businessName;

    @Column(name = "lat")
    private Double lat;

    @Column(name = "lng")
    private Double lng;

    @Column(name = "is_emergency_24h")
    private Boolean isEmergency24h;

    @Column(name = "phone")
    private String phone;

    public ClinicProfile() {}

    // Getters and Setters
    public UUID getId() { return id; }
    public String getCif() { return cif; }
    public String getBusinessName() { return businessName; }
    public Double getLat() { return lat; }
    public Double getLng() { return lng; }
    public Boolean getIsEmergency24h() { return isEmergency24h; }
    public String getPhone() { return phone; }
}
