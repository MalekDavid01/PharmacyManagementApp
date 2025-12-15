package com.SEG3502.UYP_PMS.domain.patientManagement.entities;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;

import java.util.Date;

public class Patient {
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

    public Patient(
            long PHIN,
            String firstName,
            String lastName,
            Gender gender,
            Date dateOfBirth,
            LanguagePreference language,
            String[] drugAllergiesOrIntolerances,
            long[] currentPrescriptionMedications,
            String PMIN,
            Address address) {
            this.PHIN = PHIN;
            this.firstName = firstName;
            this.lastName = lastName;
            this.gender = gender;
            this.dateOfBirth = dateOfBirth;
            this.language = language;
            this.drugAllergiesOrIntolerances = drugAllergiesOrIntolerances;
            this.currentPrescriptionMedications = currentPrescriptionMedications;
            this.PMIN = PMIN;
            this.address = address;
    }

    public void updatePatientInformation(final UpdatePatientInformationDTO patientInfo) {
        this.firstName = patientInfo.getFirstname();
        this.lastName = patientInfo.getLastname();
        this.gender = patientInfo.getGender();
        this.dateOfBirth = patientInfo.getDateOfBirth();
        this.language = patientInfo.getLanguagePreference();
        this.drugAllergiesOrIntolerances = patientInfo.getDrugAllergiesOrIntolerances();
        this.currentPrescriptionMedications = patientInfo.getCurrentPrescriptionMedications();
        this.PMIN = patientInfo.getPMIN();
        this.address = patientInfo.getAddress();
    }

    // Getters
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
