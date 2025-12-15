package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.responses.PrescriptionViewDTO;

import java.util.List;

public interface GetPatientPrescriptions {
    public List<PrescriptionViewDTO> getPatientPrescriptions(final long PHIN);
}
