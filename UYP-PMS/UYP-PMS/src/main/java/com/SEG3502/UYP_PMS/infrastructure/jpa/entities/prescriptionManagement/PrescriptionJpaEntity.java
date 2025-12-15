package com.SEG3502.UYP_PMS.infrastructure.jpa.entities.prescriptionManagement;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.MethodOfAdministration;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.RefillableType;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "prescriptions")
public class PrescriptionJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "prescription_id", nullable = false)
    private Long prescriptionId;

    @Temporal(TemporalType.DATE)
    @Column(name = "prescription_date", nullable = false)
    private Date prescriptionDate;

    @Column(name = "drug_id", nullable = false)
    private Long drugId;

    @Column(name = "drug_name", nullable = false)
    private String drugName;

    @Column(name = "drug_strength", nullable = false)
    private String drugStrength;

    @Column(name = "drug_quantity", nullable = false)
    private Integer drugQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "method_of_administration", nullable = false)
    private MethodOfAdministration methodOfAdministration;

    @Column(name = "frequency_of_administration", nullable = false)
    private String frequencyOfAdministration;

    @Column(name = "other_optional_considerations", nullable = false)
    private String otherOptionalConsiderations;

    @Enumerated(EnumType.STRING)
    @Column(name = "refillable_type", nullable = false)
    private RefillableType refillableType;

    @Column(name = "refill_count", nullable = false)
    private Integer refillCount;

    @Enumerated(EnumType.STRING)
    @Column(name = "prescription_status", nullable = false)
    private PrescriptionStatus prescriptionStatus;

    @Column(name = "lot_number")
    private Integer lotNumber;

    @Temporal(TemporalType.DATE)
    @Column(name = "expiry_date")
    private Date expiryDate;

    @Column(name = "prepared_by")
    private String preparedBy;

    @Column(name = "verified_by")
    private String verifiedBy;

    @Column(name = "patient_phin", nullable = false)
    private Long patientPHIN;

    public PrescriptionJpaEntity()
    {
        //super();
    }
    public PrescriptionJpaEntity(
        Long prescriptionId,
        Date prescriptionDate,
        Long drugId,
        String drugName,
        String drugStrength,
        int drugQuantity,
        MethodOfAdministration methodOfAdministration,
        String frequencyOfAdministration,
        String otherOptionalConsiderations,
        RefillableType refillableType,
        Integer refillCount,
        PrescriptionStatus prescriptionStatus,
        Integer lotNumber,
        Date expiryDate,
        String preparedBy,
        String verifiedBy,
        Long patientPHIN
    ) {
        //super();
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

    public void setPreparedBy(String preparedBy) {
        this.preparedBy = preparedBy;
    }

    public String getVerifiedBy() {
        return verifiedBy;
    }

    public void setVerifiedBy(String verifiedBy) {
        this.verifiedBy = verifiedBy;
    }

    public Long getPatientPHIN() {
        return patientPHIN;
    }

    public void setPatientPHIN(Long patientPHIN) {
        this.patientPHIN = patientPHIN;
    }
}
