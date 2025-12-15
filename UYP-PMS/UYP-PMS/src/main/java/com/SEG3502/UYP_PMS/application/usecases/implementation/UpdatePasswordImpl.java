package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;
import com.SEG3502.UYP_PMS.application.usecases.UpdatePassword;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class UpdatePasswordImpl implements UpdatePassword {
    private final UserManagementFacade userManagementFacade;

    UpdatePasswordImpl(UserManagementFacade userManagementFacade){
        this.userManagementFacade = userManagementFacade;
    }

    @Override
    public void updatePassword(String agentUsername, String newPassword) {
        final boolean agentExists =  userManagementFacade.agentExists(agentUsername);
        if (!agentExists) return;

        final boolean agentIsActive = userManagementFacade.agentIsActive(agentUsername);
        if (!agentIsActive) return;

        this.userManagementFacade.updatePassword(agentUsername, newPassword);
    }
}
