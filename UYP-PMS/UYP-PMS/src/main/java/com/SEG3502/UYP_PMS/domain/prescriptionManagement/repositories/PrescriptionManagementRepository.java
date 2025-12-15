package com.SEG3502.UYP_PMS.domain.prescriptionManagement.repositories;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;

import java.util.Date;
import java.util.List;

public interface PrescriptionManagementRepository {
    boolean prescriptionExists(long prescriptionId);
    Prescription getPrescription(long prescriptionId);
    PrescriptionStatus getPrescriptionStatus(long prescriptionId);
    int getNumberPrescription(long DIN, Date startDate, Date endDate);
    int getTotalQuantityPrescribed(long DIN, Date startDate, Date endDate);
    Prescription save(Prescription prescription);
    List<Prescription> getPatientPrescriptions(final long PHIN);
    List<Prescription> getPrescriptionsByStatus(final PrescriptionStatus prescriptionStatus);
}
