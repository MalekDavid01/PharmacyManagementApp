package com.SEG3502.UYP_PMS.infrastructure.external.nppes.implementation;

import com.SEG3502.UYP_PMS.infrastructure.external.healthcanada.implementation.HealthCanadaDrugApiClientImpl;
import com.SEG3502.UYP_PMS.infrastructure.external.nppes.NpiRegistryApiClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class NpiRegistryApiClientImpl implements NpiRegistryApiClient {
    private static final Logger logger = LoggerFactory.getLogger(NpiRegistryApiClientImpl.class);


    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE = "https://npiregistry.cms.hhs.gov/api/";

    @Override
    public boolean prescriberExist(long npi){
        // Build API URL
        String url = UriComponentsBuilder.fromHttpUrl(BASE)
                .queryParam("version", "2.1")
                .queryParam("number", npi)
                .toUriString();

        try {
            String body = restTemplate.getForObject(url, String.class);
            return body != null && body.contains("\"result_count\":1");
        }
        catch (Exception e) {
            logger.error("Error calling NPI Registry API at URL {} for npi {}", url, npi, e);
            return false;
        }
    }

}
