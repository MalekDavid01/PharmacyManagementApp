package com.SEG3502.UYP_PMS.contracts.testStubs.factories;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.factories.PatientManagementFactory;

public class PatientManagementFactoryStub implements PatientManagementFactory {

    public Patient createPatient(RegisterPatientDTO registerPatientDTO) {
        return new Patient(
                registerPatientDTO.retrievePHIN(),
                registerPatientDTO.retrieveFirstName(),
                registerPatientDTO.retrieveLastName(),
                registerPatientDTO.retrieveGender(),
                registerPatientDTO.retrieveDateOfBirth(),
                registerPatientDTO.retrieveLanguagePreference(),
                registerPatientDTO.retrieveDrugAllergiesOrIntolerances(),
                registerPatientDTO.retrieveCurrentPrescriptionMedications(),
                registerPatientDTO.retrievePMIN(),
                registerPatientDTO.retrieveAddress()
        );
    }
    
}
