package com.SEG3502.UYP_PMS.infrastructure.external.healthcanada;

public interface HealthCanadaDrugApiClient {
    public boolean drugExists(final long din);
}
