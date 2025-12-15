package com.SEG3502.UYP_PMS.domain.patientManagement.events;

import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

import java.util.Date;
import java.util.UUID;

public class PatientUpdated extends DomainEvent {
    private final long patientPHIN;

    public PatientUpdated(final Patient updatedPatient) {
        super();
        this.patientPHIN = updatedPatient.getPHIN();
    }

    public PatientUpdated(final UUID id, final Date occurredOn, final Patient updatedPatient) {
        super(id, occurredOn);
        this.patientPHIN = updatedPatient.getPHIN();
    }
}
