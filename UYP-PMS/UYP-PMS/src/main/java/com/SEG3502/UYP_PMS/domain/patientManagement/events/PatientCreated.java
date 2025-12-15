package com.SEG3502.UYP_PMS.domain.patientManagement.events;

import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

import java.util.Date;
import java.util.UUID;

public class PatientCreated extends DomainEvent {
    private final long patientPHIN;

    public PatientCreated(final Patient createdPatient) {
        super();
        this.patientPHIN = createdPatient.getPHIN();
    }

    public PatientCreated(final UUID id, final Date occurredOn, final Patient createdPatient) {
        super(id, occurredOn);
        this.patientPHIN = createdPatient.getPHIN();
    }

    public long getPatientPHIN() {
        return patientPHIN;
    }
}
