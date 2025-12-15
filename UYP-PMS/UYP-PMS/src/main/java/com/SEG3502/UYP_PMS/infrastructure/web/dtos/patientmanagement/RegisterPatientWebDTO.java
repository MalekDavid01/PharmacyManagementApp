package com.SEG3502.UYP_PMS.infrastructure.web.dtos.patientmanagement;

import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

public class RegisterPatientWebDTO {
    private long PHIN;
    private Patient patientInformation;

    RegisterPatientWebDTO(final long PHIN, final Patient patientInformation) {
        this.PHIN = PHIN;
        this.patientInformation = patientInformation;
    }

    public long getPHIN() {
        return PHIN;
    }

    public void setPHIN(long PHIN) {
        this.PHIN = PHIN;
    }

    public Patient getPatientInformation() {
        return patientInformation;
    }

    public void setPatientInformation(Patient patientInformation) {
        this.patientInformation = patientInformation;
    }
}
