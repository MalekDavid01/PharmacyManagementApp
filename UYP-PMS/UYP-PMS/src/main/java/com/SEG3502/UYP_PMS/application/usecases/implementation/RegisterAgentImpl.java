package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.usecases.RegisterAgent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class RegisterAgentImpl implements RegisterAgent {
    private final UserManagementFacade userManagementFacade;

    public RegisterAgentImpl(final UserManagementFacade userManagementFacade) {
        this.userManagementFacade = userManagementFacade;
    }

    @Override
    public Agent registerAgent(final String username, RegisterAgentDTO registerAgentDTO) {
        final boolean agentExists = this.userManagementFacade.agentExists(username);
        Agent agent = null;
        if (!agentExists) {
            agent = this.userManagementFacade.createAgent(registerAgentDTO);
        }
        return agent;
    }
}
