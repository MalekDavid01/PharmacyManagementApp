package com.SEG3502.UYP_PMS.infrastructure.web.dtos.prescriptionmanagement;

import java.util.Date;

public class SetPrescriptionPreparedWebDTO {
    private final int lotNumber;
    private final Date expiryDate;
    private final String operatingAgentUsername;

    SetPrescriptionPreparedWebDTO(final int lotNumber, final Date expiryDate, final String operatingAgentUsername) {
        this.lotNumber = lotNumber;
        this.expiryDate = expiryDate;
        this.operatingAgentUsername = operatingAgentUsername;
    }

    public int getLotNumber() {
        return lotNumber;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public String getOperatingAgentUsername() {
        return operatingAgentUsername;
    }
}
