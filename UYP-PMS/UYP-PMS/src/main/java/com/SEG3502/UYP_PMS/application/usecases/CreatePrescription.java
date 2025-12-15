package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;

public interface CreatePrescription {
    public void addPrescription(
            final long PHIN,
            final long drugId,
            final CreatePrescriptionDTO createPrescriptionDTO,
            final long prescriberLicenseNumber
    );
}
