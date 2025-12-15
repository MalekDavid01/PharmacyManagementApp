package com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;
import com.SEG3502.UYP_PMS.application.services.DomainEventEmitter;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.events.PrescriptionCreated;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.events.PrescriptionPrepared;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.events.PrescriptionRetrieved;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.events.PrescriptionVerified;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.factories.PrescriptionManagementFactory;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.repositories.PrescriptionManagementRepository;
import org.springframework.stereotype.Component;
import java.util.Date;
import java.util.List;

@Component
public class PrescriptionManagementFacadeImpl implements PrescriptionManagementFacade {
    private final PrescriptionManagementRepository prescriptionManagementRepository;
    private final DomainEventEmitter domainEventEmitter;
    private final PrescriptionManagementFactory prescriptionManagementFactory;

    public PrescriptionManagementFacadeImpl(
            final PrescriptionManagementRepository prescriptionManagementRepository,
            final DomainEventEmitter domainEventEmitter,
            final PrescriptionManagementFactory prescriptionManagementFactory
    ) {
        this.prescriptionManagementRepository = prescriptionManagementRepository;
        this.domainEventEmitter = domainEventEmitter;
        this.prescriptionManagementFactory = prescriptionManagementFactory;
    }

    @Override
    public boolean prescriptionExists(long prescriptionId) {
        final boolean prescriptionExists = this.prescriptionManagementRepository.prescriptionExists(prescriptionId);

        return prescriptionExists;
    }

    @Override
    public PrescriptionStatus getPrescriptionStatus(long prescriptionId) {
        final PrescriptionStatus getPrescriptionStatus = this.prescriptionManagementRepository.getPrescriptionStatus(prescriptionId);

        return getPrescriptionStatus;
    }

    @Override
    public void setPrescriptionAsRetrieved(long prescriptionId) {
        final Prescription prescription = this.prescriptionManagementRepository.getPrescription(prescriptionId);

        prescription.setPrescriptionAsRetrieved();

        this.prescriptionManagementRepository.save(prescription);

        this.domainEventEmitter.emit(
                new PrescriptionRetrieved(prescription)
        );
    }

    @Override
    public void addPrescription(final long PHIN, final CreatePrescriptionDTO prescriptionInfo) {
        final Prescription prescription = this.prescriptionManagementFactory.createPrescription(prescriptionInfo);

        prescription.addPatientToPrescription(PHIN);

        final Prescription createdPrescription = this.prescriptionManagementRepository.save(prescription);

        this.domainEventEmitter.emit(
                new PrescriptionCreated(createdPrescription)
        );
    }

    @Override
    public void preparePrescriptionFill(final long prescriptionId, final FillInfoDTO fillInfoDTO, final String operatingAgentUserName) {
        final Prescription prescription = this.prescriptionManagementRepository.getPrescription(prescriptionId);

        prescription.setPrescriptionAsPrepared();
        prescription.updateInformation(fillInfoDTO);
        prescription.setPreparedBy(operatingAgentUserName);

        this.prescriptionManagementRepository.save(prescription);

        this.domainEventEmitter.emit(
                new PrescriptionPrepared(prescription)
        );
    }

    @Override
    public void verifyPrescriptionFill(long prescriptionId, String pharmacistUsername) {
        final Prescription prescription = this.prescriptionManagementRepository.getPrescription(prescriptionId);

        prescription.setPrescriptionAsVerified();
        prescription.setVerifiedBy(pharmacistUsername);

        this.prescriptionManagementRepository.save(prescription);

        this.domainEventEmitter.emit(
                new PrescriptionVerified(prescription)
        );
    }

    @Override
    public int getNumberPrescription(long DIN, Date startDate, Date endDate) {
        return this.prescriptionManagementRepository.getNumberPrescription(DIN, startDate, endDate);
    }

    @Override
    public int getTotalQuantityPrescribed(long DIN, Date startDate, Date endDate) {
        return this.prescriptionManagementRepository.getTotalQuantityPrescribed(DIN, startDate, endDate);
    }
    
    @Override
    public List<Prescription> getPatientPrescriptions(long PHIN) {
        return this.prescriptionManagementRepository.getPatientPrescriptions(PHIN);
    }

    @Override
    public List<Prescription> getPrescriptionsByStatus(PrescriptionStatus prescriptionStatus) {
        return this.prescriptionManagementRepository.getPrescriptionsByStatus(prescriptionStatus);
    }
}
