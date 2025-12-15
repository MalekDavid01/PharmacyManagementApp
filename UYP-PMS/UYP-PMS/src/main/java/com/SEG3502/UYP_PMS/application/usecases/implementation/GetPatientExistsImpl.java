package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.usecases.GetPatientExists;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class GetPatientExistsImpl implements GetPatientExists {
    private final PatientManagementFacade patientManagementFacade;

    GetPatientExistsImpl(final PatientManagementFacade patientManagementFacade) {
        this.patientManagementFacade = patientManagementFacade;
    }

    @Override
    public boolean getPatientExists(long PHIN) {
        return this.patientManagementFacade.patientExists(PHIN);
    }
}
