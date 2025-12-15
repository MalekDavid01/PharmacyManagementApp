package com.SEG3502.UYP_PMS.adapters.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.converters.PrescriptionManagementDtoConverter;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.factories.PrescriptionManagementFactory;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

@Component
public class PrescriptionManagementDtoFactory implements PrescriptionManagementFactory {
    private final PrescriptionManagementDtoConverter prescriptionManagementDtoConverter = Mappers.getMapper(PrescriptionManagementDtoConverter.class);

    @Override
    public Prescription createPrescription(CreatePrescriptionDTO prescriptionInfo) {
        return this.prescriptionManagementDtoConverter.convertDto(prescriptionInfo);
    }
}
