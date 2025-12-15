package com.SEG3502.UYP_PMS.domain.prescriptionManagement.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;

public interface PrescriptionManagementFactory {
    public Prescription createPrescription(final CreatePrescriptionDTO prescriptionInfo);
}
