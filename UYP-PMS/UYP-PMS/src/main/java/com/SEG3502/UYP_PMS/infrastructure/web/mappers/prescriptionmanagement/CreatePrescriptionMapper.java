package com.SEG3502.UYP_PMS.infrastructure.web.mappers.prescriptionmanagement;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.prescriptionmanagement.CreatePrescriptionWebDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper
public interface CreatePrescriptionMapper {
    CreatePrescriptionDTO toCreatePrescriptionDTO(CreatePrescriptionWebDTO createPrescriptionWebDTO);
}
