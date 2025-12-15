package com.SEG3502.UYP_PMS.application.dtos.responses.converters;

import com.SEG3502.UYP_PMS.application.dtos.responses.PatientViewDTO;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import org.mapstruct.Mapper;

@Mapper
public interface PatientViewConverter {
    public PatientViewDTO convertToView(final Patient patient);
}
