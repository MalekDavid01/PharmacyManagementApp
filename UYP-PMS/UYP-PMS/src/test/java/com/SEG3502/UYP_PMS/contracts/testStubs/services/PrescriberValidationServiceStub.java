package com.SEG3502.UYP_PMS.contracts.testStubs.services;

import com.SEG3502.UYP_PMS.application.services.PrescriberValidationService;

public class PrescriberValidationServiceStub implements PrescriberValidationService {

    @Override
    public boolean validatePrescriber(long prescriberLicenseNumber) {
        return true;
    }
    
}
