package com.petconnect.backend.Perfil.MedicalHistory.infrastructure.pdf;

import com.petconnect.backend.Perfil.PetProfile.domain.PetProfile;
import com.petconnect.backend.Perfil.MedicalHistory.domain.MedicalRecord;
import com.petconnect.backend.Perfil.MedicalHistory.domain.Vaccine;
import org.springframework.stereotype.Service;
import java.util.UUID;
import java.util.List;

@Service
public class MedicalPdfGenerator {

    // private final PetProfileRepository petRepository;
    
    public MedicalPdfGenerator() {}

    /**
     * Generates a digital health passport PDF with iText/OpenPDF simulating the official card
     * with vaccine lots traceability and a QR code.
     */
    public byte[] generateDigitalHealthPassport(UUID petId) {
        // PetProfile pet = petRepository.findById(petId).orElseThrow();
        // List<MedicalRecord> records = pet.getMedicalRecords();
        
        System.out.println("Generating precise OpenPDF layout for pet " + petId);
        
        // Simulación:
        // 1. Iniciar Documento PDF
        // Document document = new Document(PageSize.A4);
        // ByteArrayOutputStream baos = new ByteArrayOutputStream();
        // PdfWriter.getInstance(document, baos);
        
        // 2. Insertar Metadatos (Nombre de la Mascota, Owner info, Raza)
        // document.add(new Paragraph("Cartilla Veterinaria Digital Válida - PetConnect"));
        // document.add(new Paragraph("Propietario ID: " + pet.getOwner().getId()));
        
        // 3. Iterar sobre medical_records filtrando type = VACUNA
        /*
        for(MedicalRecord record : records) {
             for(Vaccine v : record.getVaccines()) {
                  document.add(new Paragraph(v.getVaccineName() + " | Lote: " + v.getLotNumber() + " | F. Revacunación: " + v.getNextDueDate()));
             }
        }
        */
        
        // 4. Agregar código QR con enlace verificador (usando qrcode.react en el front o zxing aquí)
        
        // document.close();
        // return baos.toByteArray();
        
        return new byte[]{0, 1, 2, 3}; // Stub array de bytes
    }
}
