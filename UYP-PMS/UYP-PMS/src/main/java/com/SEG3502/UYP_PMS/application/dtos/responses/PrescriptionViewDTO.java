package com.SEG3502.UYP_PMS.application.dtos.responses;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.MethodOfAdministration;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.RefillableType;

import java.util.Date;

public class PrescriptionViewDTO {
    private final Long prescriptionId;
    private final Date prescriptionDate;
    private final Long drugId;
    private final String drugName;
    private final String drugStrength;
    private final String drugQuantity;
    private final MethodOfAdministration methodOfAdministration;
    private final String frequencyOfAdministration;
    private final String otherOptionalConsiderations;
    private final RefillableType refillableType;
    private final Integer refillCount;
    private final PrescriptionStatus prescriptionStatus;
    private final Integer lotNumber;
    private final Date expiryDate;
    private final String preparedBy;
    private final String verifiedBy;
    private final Long patientPHIN;

    public PrescriptionViewDTO(
        final Long prescriptionId,
        final Date prescriptionDate,
        final Long drugId,
        final String drugName,
        final String drugStrength,
        final String drugQuantity,
        final MethodOfAdministration methodOfAdministration,
        final String frequencyOfAdministration,
        final String otherOptionalConsiderations,
        final RefillableType refillableType,
        final Integer refillCount,
        final PrescriptionStatus prescriptionStatus,
        final Integer lotNumber,
        final Date expiryDate,
        final String preparedBy,
        final String verifiedBy,
        final Long patientPHIN
    ) {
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

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public Date getPrescriptionDate() {
        return prescriptionDate;
    }

    public Long getDrugId() {
        return drugId;
    }

    public String getDrugName() {
        return drugName;
    }

    public String getDrugStrength() {
        return drugStrength;
    }

    public String getDrugQuantity() {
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

    public Integer getRefillCount() {
        return refillCount;
    }

    public PrescriptionStatus getPrescriptionStatus() {
        return prescriptionStatus;
    }

    public Integer getLotNumber() {
        return lotNumber;
    }

    public Date getExpiryDate() {
        return expiryDate;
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
}
