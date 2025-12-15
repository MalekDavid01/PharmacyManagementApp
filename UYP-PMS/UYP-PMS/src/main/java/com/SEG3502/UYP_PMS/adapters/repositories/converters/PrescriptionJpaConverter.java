package com.SEG3502.UYP_PMS.adapters.repositories.converters;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.repositories.PrescriptionManagementRepository;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.prescriptionManagement.PrescriptionJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.SET_TO_NULL)
public abstract class PrescriptionJpaConverter {
    public abstract PrescriptionJpaEntity convertToJpa(Prescription prescription);


    public abstract Prescription convertToModel(PrescriptionJpaEntity prescriptionJpa);

}
