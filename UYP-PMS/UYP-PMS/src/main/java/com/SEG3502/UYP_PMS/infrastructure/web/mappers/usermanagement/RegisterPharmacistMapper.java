package com.SEG3502.UYP_PMS.infrastructure.web.mappers.usermanagement;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.usermanagement.RegisterPharmacistWebDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RegisterPharmacistMapper {
    @Mapping(target = "password", ignore = true)
    RegisterPharmacistDTO toRegisterPharmacistDTO(RegisterPharmacistWebDTO registerPharmacistWebDTO);
}
