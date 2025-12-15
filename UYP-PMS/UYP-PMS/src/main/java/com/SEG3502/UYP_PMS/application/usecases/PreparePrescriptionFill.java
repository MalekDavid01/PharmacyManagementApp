package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;

public interface PreparePrescriptionFill {
    public void preparePrescriptionFill(final long prescriptionId, final FillInfoDTO fillInfoDTO, final String operatingAgentUsername);
    public void verifyPrescriptionFill(final long prescriptionId, final String pharmacistUsername);
}
