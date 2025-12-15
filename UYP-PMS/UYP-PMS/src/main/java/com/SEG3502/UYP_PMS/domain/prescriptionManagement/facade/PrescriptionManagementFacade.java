package com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import java.util.Date;
import java.util.List;

public interface PrescriptionManagementFacade {
    public boolean prescriptionExists(final long prescriptionId);
    public PrescriptionStatus getPrescriptionStatus(final long prescriptionId);
    public void setPrescriptionAsRetrieved(final long prescriptionId);
    public void addPrescription(final long PHIN, final CreatePrescriptionDTO prescriptionInfo);
    public void preparePrescriptionFill(final long prescriptionId, final FillInfoDTO fillInfoDTO, final String operatingAgentUserName);
    public void verifyPrescriptionFill(final long prescriptionId, final String pharmacistUsername);
    public int getNumberPrescription(long DIN, Date startDate, Date endDate);
    public int getTotalQuantityPrescribed(long DIN, Date startDate, Date endDate);
    public List<Prescription> getPatientPrescriptions(final long PHIN);
    public List<Prescription> getPrescriptionsByStatus(final PrescriptionStatus prescriptionStatus);
}
