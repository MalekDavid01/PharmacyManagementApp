package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.responses.PrescriptionViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.converters.PrescriptionViewConverter;
import com.SEG3502.UYP_PMS.application.usecases.GetPrescriptionByStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetPrescriptionByStatusImpl implements GetPrescriptionByStatus {
    final PrescriptionManagementFacade prescriptionManagementFacade;

    private final PrescriptionViewConverter prescriptionViewConverter = Mappers.getMapper(PrescriptionViewConverter.class);

    GetPrescriptionByStatusImpl(PrescriptionManagementFacade prescriptionManagementFacade) {
        this.prescriptionManagementFacade = prescriptionManagementFacade;
    }

    @Override
    public List<PrescriptionViewDTO> getPrescriptionsByStatus(PrescriptionStatus prescriptionStatus) {
        return this.prescriptionViewConverter.convertToView(this.prescriptionManagementFacade.getPrescriptionsByStatus(prescriptionStatus));
    }
}
