package com.SEG3502.UYP_PMS.application.dtos.queries.converters;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface PatientManagementDtoConverter {
    @Mapping(source = "patientInformation", target = ".")
    public Patient convertDto(final RegisterPatientDTO registerPatientDTO);
}
