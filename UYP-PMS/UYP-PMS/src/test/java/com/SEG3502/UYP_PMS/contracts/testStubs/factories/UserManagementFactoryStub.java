package com.SEG3502.UYP_PMS.contracts.testStubs.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.factories.UserManagementFactory;


public class UserManagementFactoryStub implements UserManagementFactory {
    
    public Agent createAgent(RegisterAgentDTO registerAgentDTO) {
        return new Agent(
            registerAgentDTO.getUsername(),
            registerAgentDTO.getFirstname(),
            registerAgentDTO.getLastname(),
            registerAgentDTO.getEmail(),
            "tmp"
        );
    }

    @Override
    public Pharmacist createPharmacist(RegisterPharmacistDTO registerPharmacistDTO) {
        return new Pharmacist(
                registerPharmacistDTO.getUsername(),
                registerPharmacistDTO.getFirstname(),
                registerPharmacistDTO.getLastname(),
                registerPharmacistDTO.getEmail(),
                "tmp"
        );
    }

}
