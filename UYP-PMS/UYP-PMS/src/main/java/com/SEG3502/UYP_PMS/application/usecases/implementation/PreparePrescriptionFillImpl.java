package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;
import com.SEG3502.UYP_PMS.application.usecases.PreparePrescriptionFill;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import org.springframework.stereotype.Component;

@Component
public class PreparePrescriptionFillImpl implements PreparePrescriptionFill {
    private final PrescriptionManagementFacade prescriptionManagementFacade;
    private final UserManagementFacade userManagementFacade;

    public PreparePrescriptionFillImpl(PrescriptionManagementFacade prescriptionManagementFacade, UserManagementFacade userManagementFacade) {
        this.prescriptionManagementFacade = prescriptionManagementFacade;
        this.userManagementFacade = userManagementFacade;
    }

    @Override
    public void preparePrescriptionFill(long prescriptionId, FillInfoDTO fillInfoDTO, String operatingAgentUsername) {
        final boolean prescriptionExists = this.prescriptionManagementFacade.prescriptionExists(prescriptionId);
        if (!prescriptionExists) return;

        final boolean agentExists = this.userManagementFacade.agentExists(operatingAgentUsername);
        if (!agentExists) return;

        final PrescriptionStatus prescriptionStatus = this.prescriptionManagementFacade.getPrescriptionStatus(prescriptionId);
        if (prescriptionStatus != PrescriptionStatus.NEWLY_CREATED) return;

        this.prescriptionManagementFacade.preparePrescriptionFill(prescriptionId, fillInfoDTO, operatingAgentUsername);
    }

    @Override
    public void verifyPrescriptionFill(long prescriptionId, String pharmacistUsername) {
        final boolean prescriptionExists = this.prescriptionManagementFacade.prescriptionExists(prescriptionId);
        if (!prescriptionExists) return;

        final boolean pharmacistExists = this.userManagementFacade.pharmacistExists(pharmacistUsername);
        if (!pharmacistExists) return;

        final PrescriptionStatus prescriptionStatus =  this.prescriptionManagementFacade.getPrescriptionStatus(prescriptionId);
        if (prescriptionStatus != PrescriptionStatus.PREPARED) return;

        this.prescriptionManagementFacade.verifyPrescriptionFill(prescriptionId, pharmacistUsername);
    }
}
