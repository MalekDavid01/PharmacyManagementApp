package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.usecases.UnregisterAgent;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class UnregisterAgentImpl implements UnregisterAgent {
    private final UserManagementFacade userManagementFacade;

    public UnregisterAgentImpl(UserManagementFacade userManagementFacade) {
        this.userManagementFacade = userManagementFacade;
    }

    @Override
    public void unregisterAgent(String userName) {
        final boolean exists = this.userManagementFacade.agentExists(userName);

        if (!exists) return;

        final boolean isActive = this.userManagementFacade.agentIsActive(userName);

        if (!isActive) return;

        this.userManagementFacade.setAgentStatusInactive(userName);
    }
}
