package com.SEG3502.UYP_PMS.infrastructure.external.healthcanada.implementation;

import com.SEG3502.UYP_PMS.infrastructure.external.healthcanada.HealthCanadaDrugApiClient;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Component
public class HealthCanadaDrugApiClientImpl implements HealthCanadaDrugApiClient {
    private static final Logger logger = LoggerFactory.getLogger(HealthCanadaDrugApiClientImpl.class);

    private final WebClient webClient;
    private static final String BASE_URL = "https://health-products.canada.ca/api";

    public HealthCanadaDrugApiClientImpl(final WebClient webClient) {
        this.webClient =  webClient;
    }

    @Override
    public boolean drugExists(long din) {
        String url = BASE_URL + "/drug/drugproduct/?din=" + String.format("%08d", din);

        try {
            List<Map<String, Object>> response = this.webClient
                    .get()
                    .uri(url)
                    .retrieve()
                    .bodyToFlux(new ParameterizedTypeReference<Map<String, Object>>() {})
                    .collectList()
                    .block();

            return response != null && !response.isEmpty();

        } catch (Exception ex) {
            logger.error("Error calling Health Canada API at URL {} for DIN {}", url, din, ex);
            return false;
        }
    }
}