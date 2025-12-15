package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;
import com.SEG3502.UYP_PMS.application.usecases.UpdateAgent;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class UpdateAgentImpl implements UpdateAgent {
    private final UserManagementFacade userManagementFacade;

    public UpdateAgentImpl(UserManagementFacade userManagementFacade) {
        this.userManagementFacade = userManagementFacade;
    }

    @Override
    public void updateAgent(String agentUsername, UpdateAgentDTO updateAgentDTO) {
        final boolean agentExists =  userManagementFacade.agentExists(agentUsername);
        if (!agentExists) return;

        final boolean agentIsActive = userManagementFacade.agentIsActive(agentUsername);
        if (!agentIsActive) return;

        this.userManagementFacade.updateAgent(agentUsername, updateAgentDTO);
    }
}
