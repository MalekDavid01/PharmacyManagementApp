package com.SEG3502.UYP_PMS.infrastructure.web.mappers.patientmanagement;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.patientmanagement.RegisterPatientWebDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RegisterPatientMapper {
    RegisterPatientDTO toRegisterPatientDTO(RegisterPatientWebDTO registerPatientWebDTO);
}
