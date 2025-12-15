package com.SEG3502.UYP_PMS.contracts.steps;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;
import com.SEG3502.UYP_PMS.contracts.testStubs.repositories.PrescriptionManagementRepositoryStub;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Address;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Gender;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.LanguagePreference;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.repositories.PatientManagementRepository;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.MethodOfAdministration;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.RefillableType;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Administrator;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.repositories.UserManagementRepository;

import java.util.Date;

public class StepsUtils {
    
    private static Patient getPatient(){
        Address address = new Address(
            "123 Main St",
            1,
            123,
            "QC",
            "H3Z2Y7"
        );

        Patient patient = new Patient(
            123,
            "Jeph",
            "Fenelon",
            Gender.MALE,
            new Date(),
            LanguagePreference.FRENCH,
            new String[] {"Penicillin"},
            new long[] {101, 102},
            "PMIN123456", 
            address
        );
        return patient;
    }

    public static RegisterPatientDTO setRegisterPatientDTO() {
        return new RegisterPatientDTO(getPatient());
    }

    public static Patient createPatient(PatientManagementRepository patientManagementRepository) {
        Patient patient = getPatient();
        patientManagementRepository.save(patient);
    
        return patient;
    }

    public static UpdatePatientInformationDTO setUpdatePatientInfo() {
        Address address = new Address(
            "456 Elm St",
            2,
            456,
            "QC",
            "H2Y3Z8"
        );

        return new UpdatePatientInformationDTO("Jephrey", "Fenelon", Gender.MALE, LanguagePreference.ENGLISH, new String[] {"Penicillin", "Aspirin"},  new long[] {101, 102, 103}, "PMIN123456", address, new Date());
    }
    
    public static Administrator createAdministrator(UserManagementRepository userManagementRepository) {
        var administrator = new Administrator(
            "Candy Kane",
            "Racine",
            "Kane",
            "racineIsSexy@gmail.com",
            "racineIsSexy"
        );
        userManagementRepository.save(administrator);
    
        return administrator;
    }

    public static Pharmacist createPharmacist(UserManagementRepository userManagementRepository) {
        var pharmacist = new Pharmacist(
            "Candy Kane",
            "Racine",
            "Kane",
            "racineIsSexy@gmail.com",
            "racineIsSexy"
        );
        userManagementRepository.save(pharmacist);
    
        return pharmacist;
    }

    public static Agent createAgent(UserManagementRepository userManagementRepository) {
        var agent = new Agent(
            "Candy Kane",
            "Racine",
            "Kane",
            "racineIsSexy@gmail.com",
            "racineIsSexy"
        );
        userManagementRepository.save(agent);
    
        return agent;
    }

    public static RegisterAgentDTO setRegisterAgentDTO() {
        return new RegisterAgentDTO("davidMalek", "David", "Malek", "davidmalek@gmail.com");
    }

    public static UpdateAgentDTO setUpdateAgentDTO() {
        Agent updatedAgent = new Agent(
            "Candy Kane",
            "Racine updated",
            "Kane updated",
            "blipblip@gmail.com",
            "RacineWentTrickOrTreating");

        return new UpdateAgentDTO("Racine updated", "Kane updated", "blipblip@gmail.com", "RacineWentTrickOrTreating");
    }

    public static Prescription initiateExistingVerifiedPrescription(PrescriptionManagementRepositoryStub prescriptionManagementRepository) {
        Prescription prescription = new Prescription(
            1L,
            new Date(),
            101L,
            "Amoxicillin",
            "500mg",
            30,
            MethodOfAdministration.ORAL,
            "3 times a day",
            "Take with food",
            RefillableType.REFILLABLE,
            2,
            PrescriptionStatus.VERIFIED,
            12345,
            new Date(System.currentTimeMillis() + 31536000000L), // 1 year from now
            "Pharmacist A",
            "Pharmacist B",
            0L
        );
        
        prescriptionManagementRepository.save(prescription);
        return prescription;
    }

    public static Prescription getInitialPrescription(Patient patient, PrescriptionStatus status) {
        return new Prescription(
            1L,
            new Date(),
            101L,
            "Amoxicillin",
            "500mg",
            30,
            MethodOfAdministration.ORAL,
            "3 times a day",
            "Take with food",
            RefillableType.REFILLABLE,
            2,
            status,
            patient.getPHIN()
        );
    }

    public static FillInfoDTO setFillInfoDTO() {
        return new FillInfoDTO(
            12345,
            new Date(System.currentTimeMillis() + 31536000000L)
        );
    }

    public static CreatePrescriptionDTO setCreatePrescriptionDTO(Patient patient, PrescriptionStatus status) {
        final Prescription prescription = getInitialPrescription(patient, status);
        return new CreatePrescriptionDTO(
            prescription.getPrescriptionDate(),
            prescription.getDrugId(),
            prescription.getDrugName(),
            prescription.getDrugStrength(),
            prescription.getDrugQuantity(),
            prescription.getMethodOfAdministration(),
            prescription.getFrequencyOfAdministration(),
            prescription.getOtherOptionalConsiderations(),
            prescription.getRefillableType(),
            prescription.getRefillCount(),
            prescription.getPrescriptionStatus(),
            prescription.getPatientPHIN(),
            987654321L
        );
    }

    public static Prescription createInitialPrescription(PrescriptionManagementRepositoryStub prescriptionManagementRepository, PrescriptionStatus status) {
 
        Prescription prescription = getInitialPrescription(getPatient(), status);
        prescriptionManagementRepository.save(prescription);
        return prescription;
    }
}
