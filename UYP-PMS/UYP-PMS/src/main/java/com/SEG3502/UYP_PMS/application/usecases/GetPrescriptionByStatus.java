package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.responses.PrescriptionViewDTO;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;

import java.util.List;

public interface GetPrescriptionByStatus {
    public List<PrescriptionViewDTO> getPrescriptionsByStatus(final PrescriptionStatus prescriptionStatus);
}
