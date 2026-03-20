package com.petconnect.backend.Perfil.MedicalHistory.domain;

import com.petconnect.backend.Perfil.PetProfile.domain.PetProfile;
import com.petconnect.backend.Perfil.ClinicProfile.domain.ClinicProfile;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appointments", schema = "public")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pet_id")
    private PetProfile pet;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "clinic_id")
    private ClinicProfile clinic;

    @Column(name = "appointment_date", nullable = false)
    private LocalDateTime appointmentDate;

    @Column(name = "status")
    private String status; // PENDING, APPROVED, CANCELLED

    @Column(name = "reason")
    private String reason;

    public Appointment() {}

    // Getters and Setters
    public UUID getId() { return id; }
    public PetProfile getPet() { return pet; }
    public ClinicProfile getClinic() { return clinic; }
    public LocalDateTime getAppointmentDate() { return appointmentDate; }
    public String getStatus() { return status; }
    public String getReason() { return reason; }
}
