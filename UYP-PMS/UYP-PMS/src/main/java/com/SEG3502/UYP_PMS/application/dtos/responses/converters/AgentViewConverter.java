package com.SEG3502.UYP_PMS.application.dtos.responses.converters;

import com.SEG3502.UYP_PMS.application.dtos.responses.AgentViewDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import org.mapstruct.Mapper;

@Mapper
public interface AgentViewConverter {
    public AgentViewDTO convertToView(final Agent agent);
}
