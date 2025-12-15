package com.SEG3502.UYP_PMS.domain.prescriberManagement.facade.implementation;

import com.SEG3502.UYP_PMS.application.services.PrescriberValidationService;
import com.SEG3502.UYP_PMS.domain.prescriberManagement.facade.PrescriberManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class PrescriberManagementFacadeImpl implements PrescriberManagementFacade {
    private final PrescriberValidationService prescriberValidationService;

    public PrescriberManagementFacadeImpl(final PrescriberValidationService prescriberValidationService) {
        this.prescriberValidationService = prescriberValidationService;
    }

    @Override
    public boolean prescriberIsValid(long prescriberLicenseNumber) {
        final boolean prescriberIsValid = this.prescriberValidationService.validatePrescriber(prescriberLicenseNumber);

        return prescriberIsValid;
    }
}
