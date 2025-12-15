package com.SEG3502.UYP_PMS.domain.patientManagement.facade.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;
import com.SEG3502.UYP_PMS.application.services.DomainEventEmitter;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.events.PatientCreated;
import com.SEG3502.UYP_PMS.domain.patientManagement.events.PatientUpdated;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import com.SEG3502.UYP_PMS.domain.patientManagement.factories.PatientManagementFactory;
import com.SEG3502.UYP_PMS.domain.patientManagement.repositories.PatientManagementRepository;
import org.springframework.stereotype.Component;

@Component
public class PatientManagementFacadeImpl implements PatientManagementFacade {
    private final PatientManagementRepository patientManagementRepository;
    private final PatientManagementFactory patientManagementFactory;
    private final DomainEventEmitter domainEventEmitter;

    public PatientManagementFacadeImpl(
            final PatientManagementRepository patientManagementRepository,
            final PatientManagementFactory patientManagementFactory,
            final DomainEventEmitter domainEventEmitter
    ) {
        this.patientManagementRepository = patientManagementRepository;
        this.patientManagementFactory = patientManagementFactory;
        this.domainEventEmitter = domainEventEmitter;
    }

    @Override
    public boolean patientExists(final long PHIN) {
        final boolean patientExists = this.patientManagementRepository.patientExists(PHIN);

        return patientExists;
    }

    @Override
    public void updatePatient(final long PHIN, final UpdatePatientInformationDTO patientInfo) {
        final Patient patient = this.patientManagementRepository.getPatient(PHIN);

        patient.updatePatientInformation(patientInfo);

        this.patientManagementRepository.save(patient);

        this.domainEventEmitter.emit(
                new PatientUpdated(patient)
        );
    }

    @Override
    public void createPatient(final RegisterPatientDTO registerPatientDTO) {
        final Patient patient = this.patientManagementFactory.createPatient(registerPatientDTO);

        this.patientManagementRepository.save(patient);

        this.domainEventEmitter.emit(
            new PatientCreated(patient)
        );
    }

    @Override
    public Patient getPatient(long PHIN) {
        final Patient patient = this.patientManagementRepository.getPatient(PHIN);

        return patient;
    }
}
