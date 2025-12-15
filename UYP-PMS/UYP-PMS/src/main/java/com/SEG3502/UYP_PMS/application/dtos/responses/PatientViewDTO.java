package com.SEG3502.UYP_PMS.application.dtos.responses;

import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Address;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Gender;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.LanguagePreference;

import java.util.Date;

public class PatientViewDTO {
    private long PHIN;
    private String firstName;
    private String lastName;
    private Gender gender;
    private Date dateOfBirth;
    private LanguagePreference language;
    private String[] drugAllergiesOrIntolerances;
    private long[] currentPrescriptionMedications;
    private String PMIN;
    private Address address;

    public long getPHIN() {
        return PHIN;
    }

    public void setPHIN(long PHIN) {
        this.PHIN = PHIN;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LanguagePreference getLanguage() {
        return language;
    }

    public void setLanguage(LanguagePreference language) {
        this.language = language;
    }

    public String[] getDrugAllergiesOrIntolerances() {
        return drugAllergiesOrIntolerances;
    }

    public void setDrugAllergiesOrIntolerances(String[] drugAllergiesOrIntolerances) {
        this.drugAllergiesOrIntolerances = drugAllergiesOrIntolerances;
    }

    public long[] getCurrentPrescriptionMedications() {
        return currentPrescriptionMedications;
    }

    public void setCurrentPrescriptionMedications(long[] currentPrescriptionMedications) {
        this.currentPrescriptionMedications = currentPrescriptionMedications;
    }

    public String getPMIN() {
        return PMIN;
    }

    public void setPMIN(String PMIN) {
        this.PMIN = PMIN;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
