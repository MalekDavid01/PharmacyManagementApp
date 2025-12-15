package com.SEG3502.UYP_PMS.application.dtos.queries.converters;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface UserManagementDtoConverter {
    // @Mapping(source = "agentInformation", target = ".")
    public Agent convertDto(final RegisterAgentDTO registerAgentDTO);

    // @Mapping(source = "pharmacistInformation", target = ".")
    public Pharmacist convertDto(final RegisterPharmacistDTO registerPharmacistDTO);
}
