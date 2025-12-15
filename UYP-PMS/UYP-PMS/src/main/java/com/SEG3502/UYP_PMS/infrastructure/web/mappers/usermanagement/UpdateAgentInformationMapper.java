package com.SEG3502.UYP_PMS.infrastructure.web.mappers.usermanagement;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.usermanagement.UpdateAgentInformationWebDTO;
import org.mapstruct.Mapper;

@Mapper
public interface UpdateAgentInformationMapper {
    UpdateAgentDTO toUpdateAgentInformationDTO(UpdateAgentInformationWebDTO updateAgentInformationWebDTO);
}
