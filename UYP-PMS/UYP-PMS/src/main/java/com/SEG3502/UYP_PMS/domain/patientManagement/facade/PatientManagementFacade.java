package com.SEG3502.UYP_PMS.domain.patientManagement.facade;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

public interface PatientManagementFacade {
    public boolean patientExists(final long PHIN);
    public void updatePatient(final long PHIN, final UpdatePatientInformationDTO patientInfo);
    public void createPatient(final RegisterPatientDTO registerPatientDTO);
    public Patient getPatient(final long PHIN);
}
