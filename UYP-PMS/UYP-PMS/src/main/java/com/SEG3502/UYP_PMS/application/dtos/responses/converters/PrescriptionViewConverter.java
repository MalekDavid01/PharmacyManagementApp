package com.SEG3502.UYP_PMS.application.dtos.responses.converters;

import com.SEG3502.UYP_PMS.application.dtos.responses.PrescriptionViewDTO;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper
public interface PrescriptionViewConverter {
    List<PrescriptionViewDTO> convertToView(final List<Prescription> prescriptions);
}
