package com.SEG3502.UYP_PMS.infrastructure.web.mappers.prescriptionmanagement;

import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.prescriptionmanagement.SetPrescriptionPreparedWebDTO;
import org.mapstruct.Mapper;

@Mapper
public interface FillInfoMapper {
    public FillInfoDTO toFillInfoDTO(SetPrescriptionPreparedWebDTO setPrescriptionPreparedWebDTO);
}
