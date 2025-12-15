package com.SEG3502.UYP_PMS.adapters.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.converters.PatientManagementDtoConverter;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.factories.PatientManagementFactory;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Component
public class PatientManagementDtoFactory implements PatientManagementFactory {
    private final PatientManagementDtoConverter patientManagementDtoConverter = Mappers.getMapper(PatientManagementDtoConverter.class);

    @Override
    public Patient createPatient(final RegisterPatientDTO registerPatientDTO) {
        return this.patientManagementDtoConverter.convertDto(registerPatientDTO);
    }
}
