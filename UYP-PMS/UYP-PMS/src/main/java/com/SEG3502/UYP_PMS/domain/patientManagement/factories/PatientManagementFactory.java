package com.SEG3502.UYP_PMS.domain.patientManagement.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

public interface PatientManagementFactory {
    Patient createPatient(RegisterPatientDTO registerPatientDTO);
}