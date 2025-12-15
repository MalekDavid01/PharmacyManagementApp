package com.SEG3502.UYP_PMS.contracts.testStubs.repositories;

import java.util.HashMap;
import java.util.Map;

import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.repositories.PatientManagementRepository;

public class PatientManagementRepositoryStub implements PatientManagementRepository {
    private Map<Long, Patient> patients = new HashMap<>();

    public Patient getPatient(long PHIN) {
        return patients.get(PHIN);
    }

    public boolean patientExists(long PHIN) {
        return patients.containsKey(PHIN);
    }

    public void save(Patient patient) {
        patients.put(patient.getPHIN(), patient);
    }
}
