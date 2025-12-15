package com.SEG3502.UYP_PMS.adapters.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.converters.UserManagementDtoConverter;
import com.SEG3502.UYP_PMS.application.services.GeneratePasswordService;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.factories.UserManagementFactory;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserManagementDtoFactory implements UserManagementFactory {
    private final UserManagementDtoConverter userManagementDtoConverter = Mappers.getMapper(UserManagementDtoConverter.class);
    private final GeneratePasswordService generatePasswordService;

    public UserManagementDtoFactory(GeneratePasswordService generatePasswordService){
        this.generatePasswordService = generatePasswordService;
    }

    @Override
    public Agent createAgent(RegisterAgentDTO registerAgentDTO) {
        registerAgentDTO.setPassword(generatePasswordService.generatePassword());
        return this.userManagementDtoConverter.convertDto(registerAgentDTO);
    }

    @Override
    public Pharmacist createPharmacist(RegisterPharmacistDTO registerPharmacistDTO) {
        registerPharmacistDTO.setPassword(generatePasswordService.generatePassword());
        return this.userManagementDtoConverter.convertDto(registerPharmacistDTO);
    }
}