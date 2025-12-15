package com.SEG3502.UYP_PMS.contracts.testStubs.services;

import com.SEG3502.UYP_PMS.application.services.DrugValidationService;

public class DrugValidationServiceStub implements DrugValidationService {
    
    @Override
    public boolean medicationExists(final long drugId) {
        return true;
    }
    
}
