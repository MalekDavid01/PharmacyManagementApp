package com.SEG3502.UYP_PMS.application.dtos.queries;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.MethodOfAdministration;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.RefillableType;

import java.util.Date;

public class CreatePrescriptionDTO {
    private Date prescriptionDate;
    private long drugId;
    private String drugName;
    private String drugStrength;
    private int drugQuantity;
    private MethodOfAdministration methodOfAdministration;
    private String frequencyOfAdministration;
    private String otherOptionalConsiderations;
    private RefillableType refillableType;
    private int refillCount;
    private PrescriptionStatus prescriptionStatus;
    private long patientPhin;
    private long prescriberLicenseNumber;

    public CreatePrescriptionDTO(
            final Date prescriptionDate,
            final long drugId,
            final String drugName,
            final String drugStrength,
            final int drugQuantity,
            final MethodOfAdministration methodOfAdministration,
            final String frequencyOfAdministration,
            final String otherOptionalConsiderations,
            final RefillableType refillableType,
            final int refillCount,
            final PrescriptionStatus prescriptionStatus,
            final long patientPhin,
            final long prescriberLicenseNumber
    ) {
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
        this.patientPhin = patientPhin;
        this.prescriberLicenseNumber = prescriberLicenseNumber;
    }

    public Date getPrescriptionDate() {
        return prescriptionDate;
    }

    public void setPrescriptionDate(Date prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
    }

    public long getDrugId() {
        return drugId;
    }

    public void setDrugId(long drugId) {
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

    public int getDrugQuantity() {
        return drugQuantity;
    }

    public void setDrugQuantity(int drugQuantity) {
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

    public int getRefillCount() {
        return refillCount;
    }

    public void setRefillCount(int refillCount) {
        this.refillCount = refillCount;
    }

    public PrescriptionStatus getPrescriptionStatus() {
        return prescriptionStatus;
    }

    public void setPrescriptionStatus(PrescriptionStatus prescriptionStatus) {
        this.prescriptionStatus = prescriptionStatus;
    }

    public long getPatientPhin() {
        return patientPhin;
    }

    public void setPatientPhin(long patientPhin) {
        this.patientPhin = patientPhin;
    }

    public long getPrescriberLicenseNumber() {
        return prescriberLicenseNumber;
    }

    public void setPrescriberLicenseNumber(long prescriberLicenseNumber) {
        this.prescriberLicenseNumber = prescriberLicenseNumber;
    }
}
