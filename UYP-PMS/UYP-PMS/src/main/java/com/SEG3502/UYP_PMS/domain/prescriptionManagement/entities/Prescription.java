package com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities;

import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;

import java.util.Date;

public class Prescription {
    private Long prescriptionId;
    private Date prescriptionDate;
    private Long drugId;
    private String drugName;
    private String drugStrength;
    private Integer drugQuantity;
    private MethodOfAdministration methodOfAdministration;
    private String frequencyOfAdministration;
    private String otherOptionalConsiderations;
    private RefillableType refillableType;
    private Integer refillCount;
    private PrescriptionStatus prescriptionStatus;
    private Integer lotNumber;
    private Date expiryDate;
    private String preparedBy;
    private String verifiedBy;
    private Long patientPHIN;


    // Add this public no-argument constructor
    public Prescription() {
        // Initialize fields if necessary, or leave empty
    }

    public Prescription(Long prescriptionId, Date prescriptionDate, Long drugId, String drugName,
            String drugStrength, Integer drugQuantity, MethodOfAdministration methodOfAdministration,
            String frequencyOfAdministration, String otherOptionalConsiderations, RefillableType refillableType,
            Integer refillCount, PrescriptionStatus prescriptionStatus, Integer lotNumber, Date expiryDate,
            String preparedBy, String verifiedBy, Long patientPHIN) {
        this.prescriptionId = prescriptionId;
        this.prescriptionDate = prescriptionDate;
        this.drugId = drugId;
        this.drugName = drugName;
        this.drugStrength = drugStrength;
        this.drugQuantity = drugQuantity;
        this.methodOfAdministration = methodOfAdministration;
        this.frequencyOfAdministration = frequencyOfAdministration;
        this.otherOptionalConsiderations = otherOptionalConsiderations;
        this.refillableType = refillableType;
        this.refillCount = refillCount;
        this.prescriptionStatus = prescriptionStatus;
        this.lotNumber = lotNumber;
        this.expiryDate = expiryDate;
        this.preparedBy = preparedBy;
        this.verifiedBy = verifiedBy;
        this.patientPHIN = patientPHIN;
    }

    public Prescription(Long prescriptionId, Date prescriptionDate, Long drugId, String drugName,
            String drugStrength, Integer drugQuantity, MethodOfAdministration methodOfAdministration,
            String frequencyOfAdministration, String otherOptionalConsiderations, RefillableType refillableType,
            Integer refillCount, PrescriptionStatus status, Long patientPHIN) {
        this.prescriptionId = prescriptionId;
        this.prescriptionDate = prescriptionDate;
        this.drugId = drugId;
        this.drugName = drugName;
        this.drugStrength = drugStrength;
        this.drugQuantity = drugQuantity;
        this.methodOfAdministration = methodOfAdministration;
        this.frequencyOfAdministration = frequencyOfAdministration;
        this.otherOptionalConsiderations = otherOptionalConsiderations;
        this.refillableType = refillableType;
        this.refillCount = refillCount;
        this.prescriptionStatus = status;
        this.patientPHIN = patientPHIN;
    }

    public void setPrescriptionAsRetrieved() {
        this.prescriptionStatus = PrescriptionStatus.RETRIEVED;
    }

    public void addPatientToPrescription(final Long PHIN) {
        this.patientPHIN = PHIN;
    }

    public void setPrescriptionAsPrepared() {
        this.prescriptionStatus = PrescriptionStatus.PREPARED;
    }

    public void updateInformation(final FillInfoDTO fillInfoDTO) {
        this.lotNumber = fillInfoDTO.getLotNumber();
        this.expiryDate = fillInfoDTO.getExpiryDate();
    }

    public void setPreparedBy(final String operatingAgentUserName) {
        this.preparedBy = operatingAgentUserName;
    }

    public void setPrescriptionAsVerified() {
        this.prescriptionStatus = PrescriptionStatus.VERIFIED;
    }

    public void setVerifiedBy(final String pharmacistUsername) {
        this.verifiedBy = pharmacistUsername;
    }

    // Getters
    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Date getPrescriptionDate() {
        return prescriptionDate;
    }

    public void setPrescriptionDate(Date prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
    }

    public Long getDrugId() {
        return drugId;
    }

    public void setDrugId(Long drugId) {
        this.drugId = drugId;
    }

    public String getDrugName() {
        return drugName;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public String getDrugStrength() {
        return drugStrength;
    }

    public void setDrugStrength(String drugStrength) {
        this.drugStrength = drugStrength;
    }

    public Integer getDrugQuantity() {
        return drugQuantity;
    }

    public void setDrugQuantity(Integer drugQuantity) {
        this.drugQuantity = drugQuantity;
    }

    public MethodOfAdministration getMethodOfAdministration() {
        return methodOfAdministration;
    }

    public void setMethodOfAdministration(MethodOfAdministration methodOfAdministration) {
        this.methodOfAdministration = methodOfAdministration;
    }

    public String getFrequencyOfAdministration() {
        return frequencyOfAdministration;
    }

    public void setFrequencyOfAdministration(String frequencyOfAdministration) {
        this.frequencyOfAdministration = frequencyOfAdministration;
    }

    public String getOtherOptionalConsiderations() {
        return otherOptionalConsiderations;
    }

    public void setOtherOptionalConsiderations(String otherOptionalConsiderations) {
        this.otherOptionalConsiderations = otherOptionalConsiderations;
    }

    public RefillableType getRefillableType() {
        return refillableType;
    }

    public void setRefillableType(RefillableType refillableType) {
        this.refillableType = refillableType;
    }

    public Integer getRefillCount() {
        return refillCount;
    }

    public void setRefillCount(Integer refillCount) {
        this.refillCount = refillCount;
    }

    public PrescriptionStatus getPrescriptionStatus() {
        return prescriptionStatus;
    }

    public void setPrescriptionStatus(PrescriptionStatus prescriptionStatus) {
        this.prescriptionStatus = prescriptionStatus;
    }

    public Integer getLotNumber() {
        return lotNumber;
    }

    public void setLotNumber(Integer lotNumber) {
        this.lotNumber = lotNumber;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getPreparedBy() {
        return preparedBy;
    }

    public String getVerifiedBy() {
        return verifiedBy;
    }

    public Long getPatientPHIN() {
        return patientPHIN;
    }

    public void setPatientPHIN(Long patientPHIN) {
        this.patientPHIN = patientPHIN;
    }
}
