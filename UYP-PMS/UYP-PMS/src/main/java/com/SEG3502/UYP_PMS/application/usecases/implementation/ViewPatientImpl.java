package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.responses.PatientViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.converters.PatientViewConverter;
import com.SEG3502.UYP_PMS.application.usecases.ViewPatient;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Component
public class ViewPatientImpl implements ViewPatient {
    private final PatientManagementFacade patientManagementFacade;

    private final PatientViewConverter patientViewConverter = Mappers.getMapper(PatientViewConverter.class);

    ViewPatientImpl(final PatientManagementFacade patientManagementFacade) {
        this.patientManagementFacade = patientManagementFacade;
    }

    @Override
    public PatientViewDTO getPatient(long PHIN) {
        final Patient patient = this.patientManagementFacade.getPatient(PHIN);
        final PatientViewDTO patientViewDTO = this.patientViewConverter.convertToView(patient);

        return patientViewDTO;
    }
}
