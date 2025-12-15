package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.responses.DrugReportViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.converters.DrugReportViewConverter;
import com.SEG3502.UYP_PMS.application.usecases.ViewDrugReport;
import com.SEG3502.UYP_PMS.domain.drugReportGeneration.entities.DrugReport;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class ViewDrugReportImpl implements ViewDrugReport {
    private PrescriptionManagementFacade prescriptionManagementFacade;

    private DrugReportViewConverter drugReportViewConverter = Mappers.getMapper(DrugReportViewConverter.class);

    ViewDrugReportImpl(PrescriptionManagementFacade prescriptionManagementFacade){
        this.prescriptionManagementFacade = prescriptionManagementFacade;
    }


    @Override
    public DrugReportViewDTO getDrugReport(long DIN, Date startDate, Date endDate) {
        int numberPrescription = prescriptionManagementFacade.getNumberPrescription(DIN, startDate, endDate);
        int totalQuantityPrescribed = prescriptionManagementFacade.getTotalQuantityPrescribed(DIN, startDate, endDate);
        DrugReport drugReport = new DrugReport(DIN, startDate, endDate, numberPrescription, totalQuantityPrescribed);
        DrugReportViewDTO drugReportViewDTO = drugReportViewConverter.convertToView(drugReport);
        return drugReportViewDTO;
    }
}
