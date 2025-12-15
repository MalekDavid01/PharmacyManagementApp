package com.SEG3502.UYP_PMS.domain.prescriptionManagement.events;

import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;

import java.util.Date;
import java.util.UUID;

public class PrescriptionCreated extends DomainEvent {
    private final long prescriptionId;

    public PrescriptionCreated(final Prescription prescription) {
        super();
        this.prescriptionId = prescription.getPrescriptionId();
    }

    public PrescriptionCreated(final UUID id, final Date occurredOn, final Prescription prescription) {
        super(id, occurredOn);
        this.prescriptionId = prescription.getPrescriptionId();
    }

    public long getPrescriptionId(){
        return prescriptionId;
    }
}
