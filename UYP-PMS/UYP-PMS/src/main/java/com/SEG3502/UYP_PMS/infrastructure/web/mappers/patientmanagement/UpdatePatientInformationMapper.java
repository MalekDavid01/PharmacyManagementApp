package com.SEG3502.UYP_PMS.infrastructure.web.mappers.patientmanagement;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.patientmanagement.UpdatePatientInformationWebDTO;
import org.mapstruct.Mapper;

@Mapper
public interface UpdatePatientInformationMapper {
    UpdatePatientInformationDTO toUpdatePatientInformationDTO(UpdatePatientInformationWebDTO updatePatientInformationWebDTO);
}
