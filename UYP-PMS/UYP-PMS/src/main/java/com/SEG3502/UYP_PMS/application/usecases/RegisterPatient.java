package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;

public interface RegisterPatient {
    public void registerPatient(final long PHIN, final RegisterPatientDTO registerPatientDTO);
}
