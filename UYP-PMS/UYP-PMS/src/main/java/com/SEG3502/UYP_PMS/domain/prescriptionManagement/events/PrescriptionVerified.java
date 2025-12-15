package com.SEG3502.UYP_PMS.domain.prescriptionManagement.events;

import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;

import java.util.Date;
import java.util.UUID;

public class PrescriptionVerified extends DomainEvent {
    private final long prescriptionId;
    private final String verifiedBy;

    public PrescriptionVerified(final Prescription prescription) {
        super();
        this.prescriptionId = prescription.getPrescriptionId();
        this.verifiedBy = prescription.getVerifiedBy();
    }

    public PrescriptionVerified(final UUID id, final Date occurredOn, final Prescription prescription) {
        super(id, occurredOn);
        this.prescriptionId = prescription.getPrescriptionId();
        this.verifiedBy = prescription.getVerifiedBy();
    }
}
