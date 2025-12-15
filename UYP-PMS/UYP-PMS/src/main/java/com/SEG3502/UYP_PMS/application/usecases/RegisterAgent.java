package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;

public interface RegisterAgent {
    public Agent registerAgent(final String username, final RegisterAgentDTO registerAgentDTO);
}
