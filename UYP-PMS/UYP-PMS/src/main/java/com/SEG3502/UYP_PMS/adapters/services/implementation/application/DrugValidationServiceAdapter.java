package com.SEG3502.UYP_PMS.adapters.services.implementation.application;

import com.SEG3502.UYP_PMS.application.services.DrugValidationService;
import com.SEG3502.UYP_PMS.infrastructure.external.healthcanada.HealthCanadaDrugApiClient;
import org.springframework.stereotype.Component;

@Component
public class DrugValidationServiceAdapter implements DrugValidationService {
    private final HealthCanadaDrugApiClient apiClient;

    public DrugValidationServiceAdapter(HealthCanadaDrugApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @Override
    public boolean medicationExists(long drugId) {
        return this.apiClient.drugExists(drugId);
    }
}
