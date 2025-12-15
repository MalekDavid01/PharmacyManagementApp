package com.SEG3502.UYP_PMS.infrastructure.web.controllers;

import com.SEG3502.UYP_PMS.application.dtos.responses.PrescriptionViewDTO;
import com.SEG3502.UYP_PMS.application.usecases.*;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.prescriptionmanagement.CreatePrescriptionWebDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.prescriptionmanagement.SetPrescriptionPreparedWebDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.mappers.prescriptionmanagement.CreatePrescriptionMapper;
import com.SEG3502.UYP_PMS.infrastructure.web.mappers.prescriptionmanagement.FillInfoMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prescriptionmanagement")
public class PrescriptionManagementController {
    private final CreatePrescription createPrescription;
    private final PickUpMedicine pickUpMedicine;
    private final PreparePrescriptionFill preparePrescriptionFill;
    private final GetPatientPrescriptions getPatientPrescriptions;
    private final GetPrescriptionByStatus getPrescriptionByStatus;

    private final CreatePrescriptionMapper createPrescriptionMapper = Mappers.getMapper(CreatePrescriptionMapper.class);
    private final FillInfoMapper fillInfoMapper = Mappers.getMapper(FillInfoMapper.class);

    PrescriptionManagementController(
            final CreatePrescription createPrescription,
            final PickUpMedicine pickUpMedicine,
            final PreparePrescriptionFill preparePrescriptionFill,
            final GetPatientPrescriptions getPatientPrescriptions,
            final GetPrescriptionByStatus getPrescriptionByStatus
    ) {
        this.createPrescription = createPrescription;
        this.pickUpMedicine = pickUpMedicine;
        this.preparePrescriptionFill = preparePrescriptionFill;
        this.getPatientPrescriptions = getPatientPrescriptions;
        this.getPrescriptionByStatus = getPrescriptionByStatus;
    }

    @GetMapping("/listpatientprescriptions/{phin}")
    public ResponseEntity<List<PrescriptionViewDTO>> getPatientPrescriptions(@PathVariable long phin) {
        final List<PrescriptionViewDTO> prescriptions = this.getPatientPrescriptions.getPatientPrescriptions(phin);

        return ResponseEntity.ok(prescriptions);
    }

    @PostMapping("/createprescription")
    public ResponseEntity<Void> createPrescription(@RequestBody final CreatePrescriptionWebDTO createPrescriptionWebDTO) {
        this.createPrescription.addPrescription(
            createPrescriptionWebDTO.getPatientPhin(),
            createPrescriptionWebDTO.getDrugId(),
            this.createPrescriptionMapper.toCreatePrescriptionDTO(createPrescriptionWebDTO),
            createPrescriptionWebDTO.getPrescriberLicenseNumber()
        );

        return ResponseEntity.ok().build();
    }

    @GetMapping("/prescriptions")
    public ResponseEntity<List<PrescriptionViewDTO>> getPrescriptionsByStatus(@RequestParam(required = true, value = "status") PrescriptionStatus status) {
        return ResponseEntity.ok(this.getPrescriptionByStatus.getPrescriptionsByStatus(status));
    }

    @PatchMapping("/prescriptions/{prescriptionId}/setprepared")
    public ResponseEntity<Void> setPrepared(@PathVariable long prescriptionId, @RequestBody final SetPrescriptionPreparedWebDTO setPrescriptionPreparedWebDTO) {
        this.preparePrescriptionFill.preparePrescriptionFill(
            prescriptionId,
            this.fillInfoMapper.toFillInfoDTO(setPrescriptionPreparedWebDTO),
            setPrescriptionPreparedWebDTO.getOperatingAgentUsername()
        );

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/prescriptions/{prescriptionId}/setverified")
    public ResponseEntity<Void> setVerified(
            @PathVariable long prescriptionId,
            @RequestParam(required = true, value = "pharmacistusername") final String pharmacistUsername
    ) {
        this.preparePrescriptionFill.verifyPrescriptionFill(
                prescriptionId,
                pharmacistUsername
        );

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/prescriptions/{prescriptionId}/setretrieved")
    public ResponseEntity<Void> setStatusRetrieved(@PathVariable long prescriptionId) {
        this.pickUpMedicine.retrievePrescription(prescriptionId);

        return ResponseEntity.ok().build();
    }
}
