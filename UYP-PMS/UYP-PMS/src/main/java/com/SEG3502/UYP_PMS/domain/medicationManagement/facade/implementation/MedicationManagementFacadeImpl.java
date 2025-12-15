package com.SEG3502.UYP_PMS.domain.medicationManagement.facade.implementation;

import com.SEG3502.UYP_PMS.application.services.DrugValidationService;
import com.SEG3502.UYP_PMS.domain.medicationManagement.facade.MedicationManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class MedicationManagementFacadeImpl implements MedicationManagementFacade {
    final DrugValidationService drugValidationService;

    public MedicationManagementFacadeImpl(final DrugValidationService drugValidationService) {
        this.drugValidationService = drugValidationService;
    }

    @Override
    public boolean medicationExists(long drugId) {
        final boolean medicationExists = this.drugValidationService.medicationExists(drugId);

        return medicationExists;
    }
}
