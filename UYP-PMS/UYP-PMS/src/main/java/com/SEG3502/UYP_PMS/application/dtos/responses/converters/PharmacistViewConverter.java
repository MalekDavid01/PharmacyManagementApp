package com.SEG3502.UYP_PMS.application.dtos.responses.converters;

import com.SEG3502.UYP_PMS.application.dtos.responses.PharmacistViewDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import org.mapstruct.Mapper;

@Mapper
public interface PharmacistViewConverter {
    public PharmacistViewDTO convertToView(final Pharmacist pharmacist);

}
