package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.responses.PatientViewDTO;

public interface ViewPatient {
    public PatientViewDTO getPatient(final long PHIN);
}
