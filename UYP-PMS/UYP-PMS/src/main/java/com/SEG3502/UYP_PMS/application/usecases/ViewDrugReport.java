package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.responses.DrugReportViewDTO;

import java.util.Date;

public interface ViewDrugReport {
    public DrugReportViewDTO getDrugReport(long DIN, Date startDate, Date endDate);
}
