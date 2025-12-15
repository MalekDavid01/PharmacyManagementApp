package com.SEG3502.UYP_PMS.infrastructure.web.controllers;

import com.SEG3502.UYP_PMS.application.dtos.responses.PatientViewDTO;
import com.SEG3502.UYP_PMS.application.usecases.GetPatientExists;
import com.SEG3502.UYP_PMS.application.usecases.RegisterPatient;
import com.SEG3502.UYP_PMS.application.usecases.UpdatePatient;
import com.SEG3502.UYP_PMS.application.usecases.ViewPatient;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.patientmanagement.RegisterPatientWebDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.patientmanagement.UpdatePatientInformationWebDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.mappers.patientmanagement.RegisterPatientMapper;
import com.SEG3502.UYP_PMS.infrastructure.web.mappers.patientmanagement.UpdatePatientInformationMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patientmanagement")
public class PatientManagementController {
    final RegisterPatient registerPatient;
    final UpdatePatient updatePatient;
    final ViewPatient viewPatient;
    final GetPatientExists getPatientExists;

    final RegisterPatientMapper registerPatientMapper = Mappers.getMapper(RegisterPatientMapper.class);
    final UpdatePatientInformationMapper updatePatientInformationMapper = Mappers.getMapper(UpdatePatientInformationMapper.class);

    PatientManagementController(
            final RegisterPatient registerPatient,
            final UpdatePatient updatePatient,
            final ViewPatient viewPatient,
            final GetPatientExists getPatientExists
    ) {
        this.registerPatient = registerPatient;
        this.updatePatient = updatePatient;
        this.viewPatient = viewPatient;
        this.getPatientExists = getPatientExists;
    }

    @PostMapping("/registerpatient")
    public ResponseEntity<Void> registerPatient(@RequestBody final RegisterPatientWebDTO registerPatientWebDTO) {
        this.registerPatient.registerPatient(
                registerPatientWebDTO.getPHIN(),
                registerPatientMapper.toRegisterPatientDTO(registerPatientWebDTO
                ));

        return ResponseEntity.ok().build();
    }

    @GetMapping("/getpatient/{PHIN}")
    public ResponseEntity<PatientViewDTO> getPatient(@PathVariable final long PHIN) {
        final PatientViewDTO patient = this.viewPatient.getPatient(PHIN);

        return ResponseEntity.ok(patient);
    }

    @PutMapping("/updatepatient/{PHIN}")
    public ResponseEntity<Void> updatePatient(@PathVariable final long PHIN, @RequestBody final UpdatePatientInformationWebDTO updatePatientInformationWebDTO) {
        this.updatePatient.updatePatientInformation(
                PHIN,
                this.updatePatientInformationMapper.toUpdatePatientInformationDTO(updatePatientInformationWebDTO)
        );

        return ResponseEntity.ok().build();
    }

    @GetMapping("/getpatientexists/{PHIN}")
    public ResponseEntity<Boolean> getPatientExists(@PathVariable final long PHIN) {
        final boolean exists = this.getPatientExists.getPatientExists(PHIN);

        return ResponseEntity.ok(exists);
    }
}
