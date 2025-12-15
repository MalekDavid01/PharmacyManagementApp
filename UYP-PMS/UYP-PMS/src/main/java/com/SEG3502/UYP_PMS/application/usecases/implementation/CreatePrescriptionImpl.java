package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.application.usecases.CreatePrescription;
import com.SEG3502.UYP_PMS.domain.medicationManagement.facade.MedicationManagementFacade;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import com.SEG3502.UYP_PMS.domain.prescriberManagement.facade.PrescriberManagementFacade;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class CreatePrescriptionImpl implements CreatePrescription {
    private final PatientManagementFacade patientManagementFacade;
    private final PrescriberManagementFacade prescriberManagementFacade;
    private final MedicationManagementFacade medicationManagementFacade;
    private final PrescriptionManagementFacade prescriptionManagementFacade;

    public CreatePrescriptionImpl(
            final PatientManagementFacade patientManagementFacade,
            final PrescriberManagementFacade prescriberManagementFacade,
            final MedicationManagementFacade medicationManagementFacade,
            final PrescriptionManagementFacade prescriptionManagementFacade
    ) {
        this.patientManagementFacade = patientManagementFacade;
        this.prescriberManagementFacade = prescriberManagementFacade;
        this.medicationManagementFacade = medicationManagementFacade;
        this.prescriptionManagementFacade = prescriptionManagementFacade;
    }

    @Override
    public void addPrescription(
            final long PHIN,
            final long drugId,
            final CreatePrescriptionDTO createPrescriptionDTO,
            final long prescriberLicenseNumber
    ) {
        final boolean patientExists = this.patientManagementFacade.patientExists(PHIN);
        if (!patientExists) return;

        final boolean prescriberIsValid = this.prescriberManagementFacade.prescriberIsValid(prescriberLicenseNumber);
        if (!prescriberIsValid) return;

        final boolean medicationExists = this.medicationManagementFacade.medicationExists(drugId);
        if (!medicationExists) return;

        this.prescriptionManagementFacade.addPrescription(PHIN, createPrescriptionDTO);
    }
}
