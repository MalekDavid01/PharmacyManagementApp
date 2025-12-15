package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.application.usecases.RegisterPatient;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class RegisterPatientImpl implements RegisterPatient {
    private final PatientManagementFacade patientManagementFacade;

    public RegisterPatientImpl(final PatientManagementFacade patientManagementFacade) {
        this.patientManagementFacade = patientManagementFacade;
    }

    @Override
    public void registerPatient(final long PHIN, final RegisterPatientDTO registerPatientDTO) {
        final boolean patientExists = this.patientManagementFacade.patientExists(PHIN);

        if (!patientExists) {
            this.patientManagementFacade.createPatient(registerPatientDTO);
        }
    }
}
