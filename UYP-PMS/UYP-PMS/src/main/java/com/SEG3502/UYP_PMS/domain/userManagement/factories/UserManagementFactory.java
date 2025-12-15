package com.SEG3502.UYP_PMS.domain.userManagement.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;

public interface UserManagementFactory {
    Agent createAgent(RegisterAgentDTO registerAgentDTO);
    Pharmacist createPharmacist(RegisterPharmacistDTO registerPharmacistDTO);
}
