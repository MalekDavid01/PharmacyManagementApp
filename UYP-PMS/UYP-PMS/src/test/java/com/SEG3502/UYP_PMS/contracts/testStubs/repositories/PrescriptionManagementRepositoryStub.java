package com.SEG3502.UYP_PMS.contracts.testStubs.repositories;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.repositories.PrescriptionManagementRepository;

public class PrescriptionManagementRepositoryStub implements PrescriptionManagementRepository {
    private Map<Long, Prescription> prescriptions = new HashMap<>();

    public boolean prescriptionExists(long prescriptionId) {
        return prescriptions.containsKey(prescriptionId);
    }

    public Prescription getPrescription(long prescriptionId) {
        if(prescriptionExists(prescriptionId)) {
            return prescriptions.get(prescriptionId);
        }
        return null;
    }

    public PrescriptionStatus getPrescriptionStatus(long prescriptionId) {
        if(prescriptionExists(prescriptionId)) {
            return prescriptions.get(prescriptionId).getPrescriptionStatus();
        }
        return null;
    }

    public Prescription save(Prescription prescription) {
        if (prescription.getPrescriptionId() == null) {
            long newId = prescriptions.size() + 1;
            prescription.setPrescriptionId(newId);
        }

        prescriptions.put(prescription.getPrescriptionId(), prescription);

        return prescription;
    }

    public int getNumberPrescription(long DIN, Date startDate, Date endDate) {
        return 0;
    }

    public int getTotalQuantityPrescribed(long DIN, Date startDate, Date endDate) {
        return 0;
    }
    
    @Override
    public List<Prescription> getPatientPrescriptions(long PHIN) {
        // TODO: Racine
        return null;
    }

    @Override
    public List<Prescription> getPrescriptionsByStatus(PrescriptionStatus prescriptionStatus) {
        // TODO: Racine
        return null;
    }

}
