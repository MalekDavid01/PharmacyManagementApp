package com.SEG3502.UYP_PMS.application.dtos.queries;

import java.util.Date;

import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Address;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Gender;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.LanguagePreference;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

public class UpdatePatientInformationDTO {
    private String firstname;
    private String lastname;
    private Gender gender;
    private LanguagePreference languagePreference;
    private String[] drugAllergiesOrIntolerances;
    private long[] currentPrescriptionMedications;
    private String PMIN;
    private Address address;
    private Date dateOfBirth;


    public UpdatePatientInformationDTO(
            String firstname,
            String lastname,
            Gender gender,
            LanguagePreference languagePreference,
            String[] drugAllergiesOrIntolerances,
            long[] currentPrescriptionMedications,
            String PMIN,
            Address address,
            Date dateOfBirth
    ) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.gender = gender;
        this.languagePreference = languagePreference;
        this.drugAllergiesOrIntolerances = drugAllergiesOrIntolerances;
        this.currentPrescriptionMedications = currentPrescriptionMedications;
        this.PMIN = PMIN;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public Gender getGender() {
        return gender;
    }

    public LanguagePreference getLanguagePreference() {
        return languagePreference;
    }

    public String[] getDrugAllergiesOrIntolerances() {
        return drugAllergiesOrIntolerances;
    }

    public long[] getCurrentPrescriptionMedications() {
        return currentPrescriptionMedications;
    }

    public String getPMIN() {
        return PMIN;
    }

    public Address getAddress() {
        return address;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setLanguagePreference(LanguagePreference languagePreference) {
        this.languagePreference = languagePreference;
    }

    public void setDrugAllergiesOrIntolerances(String[] drugAllergiesOrIntolerances) {
        this.drugAllergiesOrIntolerances = drugAllergiesOrIntolerances;
    }

    public void setCurrentPrescriptionMedications(long[] currentPrescriptionMedications) {
        this.currentPrescriptionMedications = currentPrescriptionMedications;
    }

    public void setPMIN(String PMIN) {
        this.PMIN = PMIN;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
