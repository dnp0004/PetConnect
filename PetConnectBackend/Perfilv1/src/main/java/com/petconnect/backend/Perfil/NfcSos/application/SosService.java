package com.petconnect.backend.Perfil.NfcSos.application;

import com.petconnect.backend.Perfil.NfcSos.domain.NfcSos;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.HashMap;
import java.util.Map;

@Service
public class SosService {

    // private final NfcTagRepository nfcTagRepository;
    // private final MedicalRecordRepository medicalRecordRepository;

    public SosService() {}

    /**
     * Scans an NFC tag by its identifier. If the status is PERDIDO, 
     * returns a DTO with crucial pet information, medical allergies, and owner's contact.
     * Also triggers a domain event for user notification.
     */
    public Map<String, Object> scanNfcTag(String tagIdentifier) {
        // Simulating DB fetch
        // Optional<NfcSos> optionalTag = nfcTagRepository.findByTagIdentifier(tagIdentifier);
        NfcSos nfcTag = new NfcSos(); // Simulado para el ejemplo
        
        if ("PERDIDO".equalsIgnoreCase(nfcTag.getStatus())) {
            // Simulate Domain Event trigger for push notifications
            System.out.println("NfcScannedEvent Triggered: Notificando al dueño del tag " + tagIdentifier);

            Map<String, Object> emergencyDto = new HashMap<>();
            
            if (nfcTag.getPet() != null) {
                emergencyDto.put("petPhotoUrl", nfcTag.getPet().getPhotoUrl());
                emergencyDto.put("petName", nfcTag.getPet().getName());
                
                // Collect critical medical allergies
                // List<String> criticalNotes = medicalRecordRepository.findCriticalNotesByPetId(nfcTag.getPet().getId());
                emergencyDto.put("medicalObservations", "Alergias simuladas o críticas aquí");
            }

            if (Boolean.TRUE.equals(nfcTag.getShowOwnerPhone())) {
                emergencyDto.put("ownerPhone", nfcTag.getPhone());
            }

            if (Boolean.TRUE.equals(nfcTag.getShowMedicalRecords())) {
                 emergencyDto.put("medicalHistoryLink", "/api/medical-history/view/" + nfcTag.getPet().getId());
            }

            return emergencyDto;
        }

        // Si está ACTIVO, simplemente redirige a la red social o perfil público de mascota
        return Map.of("status", "ACTIVO", "redirectUrl", "/pet/" + nfcTag.getPet().getId());
    }
}
