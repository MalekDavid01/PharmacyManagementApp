package com.SEG3502.UYP_PMS.infrastructure.web.controllers;

import com.SEG3502.UYP_PMS.application.services.PrescriberValidationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prescribermanagement")
public class PrescriberManagementController {
    private final PrescriberValidationService prescriberValidationService;

    PrescriberManagementController(final PrescriberValidationService prescriberValidationService) {
        this.prescriberValidationService = prescriberValidationService;
    }

    @GetMapping("/validateprescriber")
    public ResponseEntity<Boolean> validatePrescriber(
            @RequestParam(required = true, name = "npi") final long npi
    ) {
        return ResponseEntity.ok(this.prescriberValidationService.validatePrescriber(npi));
    }
}
