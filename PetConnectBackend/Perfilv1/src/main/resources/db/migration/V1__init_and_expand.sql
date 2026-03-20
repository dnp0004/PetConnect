-- PetConnect DB Migration & Expansion Script

-- 1. Modify Existing Tables
ALTER TABLE public.users 
ADD COLUMN IF NOT EXISTS dni_nie VARCHAR(50),
ADD COLUMN IF NOT EXISTS is_dni_verified BOOLEAN DEFAULT FALSE,
ADD COLUMN IF NOT EXISTS address TEXT;

ALTER TABLE public.nfc_tags 
ADD COLUMN IF NOT EXISTS show_medical_records BOOLEAN DEFAULT FALSE,
ADD COLUMN IF NOT EXISTS show_owner_phone BOOLEAN DEFAULT TRUE;

-- 2. Create New Tables for Medical & Clinic Expansion
CREATE TABLE IF NOT EXISTS public.clinics (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    cif VARCHAR(50) UNIQUE NOT NULL,
    business_name VARCHAR(255) NOT NULL,
    lat DOUBLE PRECISION,
    lng DOUBLE PRECISION,
    is_emergency_24h BOOLEAN DEFAULT FALSE,
    phone VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS public.medical_records (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    pet_id UUID REFERENCES public.pets(id) ON DELETE CASCADE,
    clinic_id UUID REFERENCES public.clinics(id) ON DELETE SET NULL,
    record_type VARCHAR(50) NOT NULL, -- Enum: VACUNA, CIRUGIA, CONSULTA
    date TIMESTAMP NOT NULL DEFAULT NOW(),
    veterinarian_name VARCHAR(255),
    clinical_notes TEXT,
    attachments_urls TEXT[]
);

CREATE TABLE IF NOT EXISTS public.vaccines (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    medical_record_id UUID REFERENCES public.medical_records(id) ON DELETE CASCADE,
    vaccine_name VARCHAR(255) NOT NULL,
    manufacturer VARCHAR(255),
    lot_number VARCHAR(100),
    next_due_date DATE
);

CREATE TABLE IF NOT EXISTS public.appointments (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    pet_id UUID REFERENCES public.pets(id) ON DELETE CASCADE,
    clinic_id UUID REFERENCES public.clinics(id) ON DELETE CASCADE,
    appointment_date TIMESTAMP NOT NULL,
    status VARCHAR(50) DEFAULT 'PENDING',
    reason TEXT
);
