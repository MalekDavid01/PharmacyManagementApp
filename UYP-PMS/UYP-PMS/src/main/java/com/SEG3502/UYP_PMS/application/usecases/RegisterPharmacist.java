package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;

public interface RegisterPharmacist {
    public Pharmacist registerPharmacist(final String username, final RegisterPharmacistDTO registerPharmacistDTO);
}
