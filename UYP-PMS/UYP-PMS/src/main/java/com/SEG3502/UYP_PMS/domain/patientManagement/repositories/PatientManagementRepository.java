package com.SEG3502.UYP_PMS.domain.patientManagement.repositories;

import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;

public interface PatientManagementRepository {
    boolean patientExists(long PHIN); //refers to existsByPhin(long phin);
    Patient getPatient(long PHIN); //refers to findByPhin(long phin);
    void save(Patient patient);
}
