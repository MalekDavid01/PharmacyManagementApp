package com.SEG3502.UYP_PMS.application.dtos.responses.converters;

import com.SEG3502.UYP_PMS.application.dtos.responses.DrugReportViewDTO;
import com.SEG3502.UYP_PMS.domain.drugReportGeneration.entities.DrugReport;
import org.mapstruct.Mapper;

@Mapper
public interface DrugReportViewConverter {
    public DrugReportViewDTO convertToView(DrugReport drugReport);
}
