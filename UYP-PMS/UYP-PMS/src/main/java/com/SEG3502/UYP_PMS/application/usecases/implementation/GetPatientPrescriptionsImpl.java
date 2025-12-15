package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.responses.PrescriptionViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.converters.PrescriptionViewConverter;
import com.SEG3502.UYP_PMS.application.usecases.GetPatientPrescriptions;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GetPatientPrescriptionsImpl implements GetPatientPrescriptions {
    private final PrescriptionManagementFacade prescriptionManagementFacade;
    private final PatientManagementFacade patientManagementFacade;

    private final PrescriptionViewConverter prescriptionViewConverter = Mappers.getMapper(PrescriptionViewConverter.class);

    GetPatientPrescriptionsImpl(
            final PrescriptionManagementFacade prescriptionManagementFacade,
            final PatientManagementFacade patientManagementFacade
    ) {
        this.prescriptionManagementFacade = prescriptionManagementFacade;
        this.patientManagementFacade = patientManagementFacade;
    }

    @Override
    public List<PrescriptionViewDTO> getPatientPrescriptions(long PHIN) {
        final boolean patientExists = this.patientManagementFacade.patientExists(PHIN);

        if (!patientExists) {
            throw new IllegalArgumentException("Patient not found");
        }

        final List<PrescriptionViewDTO> prescriptionViewDTOS = this.prescriptionViewConverter.convertToView(this.prescriptionManagementFacade.getPatientPrescriptions(PHIN));

        return prescriptionViewDTOS;
    }
}
