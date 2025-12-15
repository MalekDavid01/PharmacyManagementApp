package com.SEG3502.UYP_PMS.contracts.testStubs.services;

import java.util.ArrayList;
import java.util.List;

import com.SEG3502.UYP_PMS.application.services.DomainEventEmitter;
import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.patientManagement.events.PatientCreated;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.events.PrescriptionCreated;
import com.SEG3502.UYP_PMS.domain.userManagement.events.AgentCreated;


public class DomainEventEmitterStub implements DomainEventEmitter {
    private List<DomainEvent> emitted = new ArrayList<DomainEvent>();

    @Override
    public void emit(DomainEvent event) {
        emitted.add(event);
    }

    public PatientCreated retrievePatientCreatedEvent() {
        for (DomainEvent event : emitted) {
            if (event instanceof PatientCreated) {
                return (PatientCreated) event;
            }
        }
        return null;
    }

    public PrescriptionCreated retrievePrescriptionCreatedEvent() {
        for (DomainEvent event : emitted) {
            if (event instanceof PrescriptionCreated) {
                return (PrescriptionCreated) event;
            }
        }
        return null;
    }

    public AgentCreated retrieveAgentCreatedEvent() {
        for (DomainEvent event : emitted) {
            if (event instanceof AgentCreated) {
                return (AgentCreated) event;
            }
        }
        return null;
    }
}
