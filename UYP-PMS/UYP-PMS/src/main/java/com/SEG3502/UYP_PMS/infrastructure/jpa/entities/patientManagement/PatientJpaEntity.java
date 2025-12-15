package com.SEG3502.UYP_PMS.infrastructure.jpa.entities.patientManagement;

import java.util.Date;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Gender;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.LanguagePreference;
import jakarta.persistence.*;

@Entity
@Table(name = "patients")
public class PatientJpaEntity {
    @Id
    @Column(name="phin", nullable = false)
    private Long phin;

    @Column(name="first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private Gender gender;

    @Temporal(TemporalType.DATE)
    @Column(name = "date_of_birth", nullable = false)
    private Date dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(name = "language", nullable = false)
    private LanguagePreference language;

    //Store as a string separated by a comma (e.g. penincilin, asprin)
    @Column(name = "drug_allergies_or_intolerances")
    private String drugAllergiesOrIntolerances;

    // Same idea for prescription IDs (e.g. "123,456,789")
    @Column(name = "current_prescription_medications")
    private String currentPrescriptionMedications; 
    
    @Column(name="pmin")
    private String pmin;

    @Embedded
    private AddressJpaVO address;
    

    public PatientJpaEntity(){
    }
    public PatientJpaEntity(
        Long phin,
        String firstName,
        String lastName,
        Gender gender,
        Date dateOfBirth,
        LanguagePreference language,
        String drugAllergiesOrIntolerances,
        String currentPrescriptionMedications,
        String pmin,
        AddressJpaVO address
    ){
        this.phin = phin;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.language = language;
        this.drugAllergiesOrIntolerances = drugAllergiesOrIntolerances;
        this.currentPrescriptionMedications = currentPrescriptionMedications;
        this.pmin = pmin;
        this.address = address;
    }

    public Long getPhin() {
        return phin;
    }

    public void setPhin(Long phin) {
        this.phin = phin;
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

    public String getDrugAllergiesOrIntolerances() {
        return drugAllergiesOrIntolerances;
    }

    public void setDrugAllergiesOrIntolerances(String drugAllergiesOrIntolerances) {
        this.drugAllergiesOrIntolerances = drugAllergiesOrIntolerances;
    }

    public String getCurrentPrescriptionMedications() {
        return currentPrescriptionMedications;
    }

    public void setCurrentPrescriptionMedications(String currentPrescriptionMedications) {
        this.currentPrescriptionMedications = currentPrescriptionMedications;
    }

    public String getPmin() {
        return pmin;
    }

    public void setPmin(String pmin) {
        this.pmin = pmin;
    }

    public AddressJpaVO getAddress() {
        return address;
    }

    public void setAddress(AddressJpaVO address) {
        this.address = address;
    }
}
