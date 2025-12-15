package com.SEG3502.UYP_PMS.application.dtos.queries;

import java.util.Date;

import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Address;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Gender;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.LanguagePreference;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

public class RegisterPatientDTO {
    private Patient patientInformation;

    public RegisterPatientDTO(Patient patientInformation) {
        this.patientInformation = patientInformation;
    }

    public Patient getPatientInformation() {
        return this.patientInformation;
    }

    public long retrievePHIN() {
        return patientInformation.getPHIN();
    }

    public String retrieveFirstName() {
        return patientInformation.getFirstName();
    }

    public String retrieveLastName() {
        return patientInformation.getLastName();
    }

    public Gender retrieveGender() {
        return patientInformation.getGender();
    }

    public Date retrieveDateOfBirth() {
        return patientInformation.getDateOfBirth();
    }

    public LanguagePreference retrieveLanguagePreference() {
        return patientInformation.getLanguage();
    }

    public String[] retrieveDrugAllergiesOrIntolerances() {
        return patientInformation.getDrugAllergiesOrIntolerances();
    }

    public long[] retrieveCurrentPrescriptionMedications() {
        return patientInformation.getCurrentPrescriptionMedications();
    }

    public String retrievePMIN() {
        return patientInformation.getPMIN();
    }

    public Address retrieveAddress() {
        return patientInformation.getAddress();
    }
}
