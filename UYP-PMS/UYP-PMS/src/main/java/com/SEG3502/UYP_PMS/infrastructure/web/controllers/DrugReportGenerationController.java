package com.SEG3502.UYP_PMS.infrastructure.web.controllers;

import com.SEG3502.UYP_PMS.application.dtos.responses.DrugReportViewDTO;
import com.SEG3502.UYP_PMS.application.usecases.ViewDrugReport;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequestMapping("/drugreportgeneration")
public class DrugReportGenerationController {
    private ViewDrugReport viewDrugReport;

    public DrugReportGenerationController(ViewDrugReport viewDrugReport){
        this.viewDrugReport = viewDrugReport;
    }

    @GetMapping("/getdrugreport")
    public ResponseEntity<DrugReportViewDTO> getDrugReport(
            @RequestParam(required = true, name = "din") final long DIN,
            @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX")
            @RequestParam(required = true, name = "startdate") final Date startdate,
            @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX")
            @RequestParam(required = true, name = "enddate") final Date enddate
            ){
        DrugReportViewDTO drugReportViewDTO  = this.viewDrugReport.getDrugReport(DIN, startdate, enddate);
        return ResponseEntity.ok(drugReportViewDTO);
    }



}

