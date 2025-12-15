package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.application.usecases.RegisterPharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class RegisterPharmacistImpl implements RegisterPharmacist {
    private final UserManagementFacade userManagementFacade;

    public RegisterPharmacistImpl(final UserManagementFacade userManagementFacade) {
        this.userManagementFacade = userManagementFacade;
    }

    @Override
    public Pharmacist registerPharmacist(String username, RegisterPharmacistDTO registerPharmacistDTO) {
        final boolean agentExists = this.userManagementFacade.agentExists(username);
        Pharmacist pharmacist = null;
        if (!agentExists) {
            pharmacist = this.userManagementFacade.createPharmacist(registerPharmacistDTO);
        }
        return pharmacist;
    }
}
