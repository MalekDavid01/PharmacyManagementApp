package com.SEG3502.UYP_PMS.application.dtos.queries.converters;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface PrescriptionManagementDtoConverter {
    @Mapping(source = "patientPhin", target = "patientPHIN")
    @Mapping(target = "preparedBy", ignore = true)
    @Mapping(target = "verifiedBy", ignore = true)
    @Mapping(target = "lotNumber", ignore = true)
    @Mapping(target = "expiryDate", ignore = true)
    @Mapping(target = "prescriptionId", ignore = true)
    Prescription convertDto(final CreatePrescriptionDTO createPrescriptionDTO);
}
