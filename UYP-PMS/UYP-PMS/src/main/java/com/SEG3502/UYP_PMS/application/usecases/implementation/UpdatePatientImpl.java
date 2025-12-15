package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;
import com.SEG3502.UYP_PMS.application.usecases.UpdatePatient;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class UpdatePatientImpl implements UpdatePatient {
    private final PatientManagementFacade patientManagementFacade;

    public UpdatePatientImpl(PatientManagementFacade patientManagementFacade) {
        this.patientManagementFacade = patientManagementFacade;
    }

    @Override
    public void updatePatientInformation(final long PHIN, final UpdatePatientInformationDTO patientInfo) {
        final boolean patientExists = this.patientManagementFacade.patientExists(PHIN);

        if (patientExists) {
            this.patientManagementFacade.updatePatient(PHIN, patientInfo);
        }
    }
}
