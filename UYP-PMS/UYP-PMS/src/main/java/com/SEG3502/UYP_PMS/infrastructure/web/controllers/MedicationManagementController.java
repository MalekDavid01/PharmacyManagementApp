package com.SEG3502.UYP_PMS.infrastructure.web.controllers;

import com.SEG3502.UYP_PMS.application.services.DrugValidationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/medicationmanagement")
public class MedicationManagementController {
    private final DrugValidationService drugValidationService;

    MedicationManagementController(final DrugValidationService drugValidationService) {
        this.drugValidationService = drugValidationService;
    }

    @GetMapping("/validatedin")
    public ResponseEntity<Boolean> validateDIN(
            @RequestParam(required = true, name = "din") final long DIN
    ) {
        return ResponseEntity.ok(this.drugValidationService.medicationExists(DIN));
    }
}
