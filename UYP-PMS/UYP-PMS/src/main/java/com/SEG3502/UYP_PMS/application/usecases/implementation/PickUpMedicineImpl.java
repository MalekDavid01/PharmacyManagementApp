package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.usecases.PickUpMedicine;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class PickUpMedicineImpl implements PickUpMedicine {
    private final PrescriptionManagementFacade prescriptionManagementFacade;

    public PickUpMedicineImpl(final PrescriptionManagementFacade prescriptionManagementFacade) {
        this.prescriptionManagementFacade = prescriptionManagementFacade;
    }

    @Override
    public void retrievePrescription(final long prescriptionId) {
        final boolean exists = this.prescriptionManagementFacade.prescriptionExists(prescriptionId);

        if (!exists) return;

        final PrescriptionStatus status = this.prescriptionManagementFacade.getPrescriptionStatus(prescriptionId);

        if (status != PrescriptionStatus.VERIFIED) return;

        this.prescriptionManagementFacade.setPrescriptionAsRetrieved(prescriptionId);
    }
}
