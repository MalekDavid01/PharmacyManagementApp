package com.SEG3502.UYP_PMS.infrastructure.web.mappers.usermanagement;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.usermanagement.RegisterAgentWebDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RegisterAgentMapper {
    @Mapping(target = "password", ignore = true)
    RegisterAgentDTO toRegisterAgentDTO(RegisterAgentWebDTO registerAgentWebDTO);
}
