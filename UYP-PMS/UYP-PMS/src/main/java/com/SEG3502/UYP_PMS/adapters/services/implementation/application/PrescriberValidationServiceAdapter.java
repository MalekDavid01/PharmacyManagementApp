package com.SEG3502.UYP_PMS.adapters.services.implementation.application;

import com.SEG3502.UYP_PMS.application.services.PrescriberValidationService;
import com.SEG3502.UYP_PMS.infrastructure.external.nppes.NpiRegistryApiClient;
import org.springframework.stereotype.Component;

@Component
public class PrescriberValidationServiceAdapter implements PrescriberValidationService {
    private final NpiRegistryApiClient apiClient;

    public PrescriberValidationServiceAdapter(NpiRegistryApiClient apiClient){
        this.apiClient = apiClient;
    }

    @Override
    public boolean validatePrescriber(long npi){
        return this.apiClient.prescriberExist(npi);
    }
}
