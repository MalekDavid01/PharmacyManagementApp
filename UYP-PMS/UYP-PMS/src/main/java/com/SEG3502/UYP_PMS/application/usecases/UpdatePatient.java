package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;

public interface UpdatePatient {
    public void updatePatientInformation(final long PHIN, final UpdatePatientInformationDTO updatePatientInformationDTO);
}
