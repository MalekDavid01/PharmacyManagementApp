package com.SEG3502.UYP_PMS.infrastructure.web.dtos.prescriptionmanagement;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.MethodOfAdministration;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.RefillableType;

import java.util.Date;

public class CreatePrescriptionWebDTO {
    private final Date prescriptionDate;
    private final long drugId;
    private final String drugName;
    private final String drugStrength;
    private final int drugQuantity;
    private final MethodOfAdministration methodOfAdministration;
    private final String frequencyOfAdministration;
    private final String otherOptionalConsiderations;
    private final RefillableType refillableType;
    private final int refillCount;
    private final PrescriptionStatus prescriptionStatus;
    private final long patientPhin;
    private final long prescriberLicenseNumber;

    CreatePrescriptionWebDTO(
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

    public long getDrugId() {
        return drugId;
    }

    public String getDrugName() {
        return drugName;
    }

    public String getDrugStrength() {
        return drugStrength;
    }

    public int getDrugQuantity() {
        return drugQuantity;
    }

    public MethodOfAdministration getMethodOfAdministration() {
        return methodOfAdministration;
    }

    public String getFrequencyOfAdministration() {
        return frequencyOfAdministration;
    }

    public String getOtherOptionalConsiderations() {
        return otherOptionalConsiderations;
    }

    public RefillableType getRefillableType() {
        return refillableType;
    }

    public int getRefillCount() {
        return refillCount;
    }

    public PrescriptionStatus getPrescriptionStatus() {
        return prescriptionStatus;
    }

    public long getPatientPhin() {
        return patientPhin;
    }

    public long getPrescriberLicenseNumber() {
        return prescriberLicenseNumber;
    }
}
