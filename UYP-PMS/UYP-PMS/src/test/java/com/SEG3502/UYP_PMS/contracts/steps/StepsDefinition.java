package com.SEG3502.UYP_PMS.contracts.steps;

import com.SEG3502.UYP_PMS.application.dtos.queries.CreatePrescriptionDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.FillInfoDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPatientDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdatePatientInformationDTO;
import com.SEG3502.UYP_PMS.application.usecases.PickUpMedicine;
import com.SEG3502.UYP_PMS.application.usecases.PreparePrescriptionFill;
import com.SEG3502.UYP_PMS.application.usecases.RegisterAgent;
import com.SEG3502.UYP_PMS.application.usecases.RegisterPatient;
import com.SEG3502.UYP_PMS.application.usecases.UnregisterAgent;
import com.SEG3502.UYP_PMS.application.usecases.UpdateAgent;
import com.SEG3502.UYP_PMS.application.usecases.UpdatePatient;
import com.SEG3502.UYP_PMS.application.usecases.implementation.CreatePrescriptionImpl;
import com.SEG3502.UYP_PMS.application.usecases.implementation.PickUpMedicineImpl;
import com.SEG3502.UYP_PMS.application.usecases.implementation.PreparePrescriptionFillImpl;
import com.SEG3502.UYP_PMS.application.usecases.implementation.RegisterAgentImpl;
import com.SEG3502.UYP_PMS.application.usecases.implementation.RegisterPatientImpl;
import com.SEG3502.UYP_PMS.application.usecases.implementation.UnregisterAgentImpl;
import com.SEG3502.UYP_PMS.application.usecases.implementation.UpdateAgentImpl;
import com.SEG3502.UYP_PMS.application.usecases.implementation.UpdatePatientImpl;
import com.SEG3502.UYP_PMS.contracts.testStubs.factories.PatientManagementFactoryStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.factories.PrescriptionManagementFactoryStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.factories.UserManagementFactoryStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.repositories.PatientManagementRepositoryStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.repositories.PrescriptionManagementRepositoryStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.repositories.UserManagementRepositoryStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.services.DomainEventEmitterStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.services.DrugValidationServiceStub;
import com.SEG3502.UYP_PMS.contracts.testStubs.services.PrescriberValidationServiceStub;
import com.SEG3502.UYP_PMS.domain.medicationManagement.facade.MedicationManagementFacade;
import com.SEG3502.UYP_PMS.domain.medicationManagement.facade.implementation.MedicationManagementFacadeImpl;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Address;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.PatientManagementFacade;
import com.SEG3502.UYP_PMS.domain.patientManagement.facade.implementation.PatientManagementFacadeImpl;
import com.SEG3502.UYP_PMS.domain.prescriberManagement.facade.PrescriberManagementFacade;
import com.SEG3502.UYP_PMS.domain.prescriberManagement.facade.implementation.PrescriberManagementFacadeImpl;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.PrescriptionManagementFacade;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.facade.implementation.PrescriptionManagementFacadeImpl;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Administrator;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.implementation.UserManagementFacadeImpl;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;


public class StepsDefinition {
    private PatientManagementFactoryStub patientManagementFactory = new PatientManagementFactoryStub();
    private PatientManagementRepositoryStub patientManagementRepository = new PatientManagementRepositoryStub();
    private Patient patient = null;
    private Long newPatientPHIN = null;
    private Patient newPatient = null;
    private RegisterPatientDTO registerPatientInfo = null;
    private UpdatePatientInformationDTO updatePatientInfo = null;

    private UserManagementFactoryStub userManagementFactory = new UserManagementFactoryStub();
    private UserManagementRepositoryStub userManagementRepository = new UserManagementRepositoryStub();
    private Administrator administrator = null;
    private Pharmacist pharmacist = null;
    private Agent agent = null;
    private String newAgentUsername = null;
    private Agent newAgent = null;
    private RegisterAgentDTO registerAgentInfo = null;
    private UpdateAgentDTO updateAgentInfo = null;

    private PrescriptionManagementFactoryStub prescriptionManagementFactory = new PrescriptionManagementFactoryStub();
    private PrescriptionManagementRepositoryStub prescriptionManagementRepository = new PrescriptionManagementRepositoryStub();
    private Prescription prescription = null;
    private Long newPrescriptionID = null;
    private Prescription newPrescription = null;
    private CreatePrescriptionDTO createPrescriptionInfo = null;
    private FillInfoDTO fillInfoDTO = null;

    private DomainEventEmitterStub domainEventEmitter = new DomainEventEmitterStub();
    private DrugValidationServiceStub drugValidationService = new DrugValidationServiceStub();
    private PrescriberValidationServiceStub prescriberValidationService = new PrescriberValidationServiceStub();

    /*
     * Register Patient Steps
     */

    @Given("the pharmacist is logged into the system")
    public void the_pharmacist_is_logged_into_the_system() {
        pharmacist = StepsUtils.createPharmacist(userManagementRepository);
        Assertions.assertNotNull(pharmacist);
    }

    @Given("the provided patient information doesn't match an existing patient")
    public void the_provided_patient_information_doesnt_match_an_existing_patient() {
        registerPatientInfo = StepsUtils.setRegisterPatientDTO();
        Assertions.assertFalse(patientManagementRepository.patientExists(registerPatientInfo.retrievePHIN()));
    }

    @When("the application command registerPatient is invoked")
    public void the_application_command_registerPatient_is_invoked() {
        PatientManagementFacade patientManagementFacade = new PatientManagementFacadeImpl(patientManagementRepository, patientManagementFactory, domainEventEmitter);

        RegisterPatient registerPatientUseCase = new RegisterPatientImpl(patientManagementFacade);

        registerPatientUseCase.registerPatient(registerPatientInfo.retrievePHIN(), registerPatientInfo);
    }

    @Then("a new patient is created")
    public void a_new_patient_is_created() {
        newPatientPHIN = domainEventEmitter.retrievePatientCreatedEvent().getPatientPHIN();
        Assertions.assertNotNull(newPatientPHIN);
    }

    @Then("the new patient is initialized from the Register Patient DTO")
    public void the_new_patient_is_initialized_from_the_Register_Patient_DTO() {
        
        newPatient = patientManagementRepository.getPatient(newPatientPHIN);

        Assertions.assertNotNull(newPatient);
        Assertions.assertEquals(registerPatientInfo.retrieveFirstName(), newPatient.getFirstName());
        Assertions.assertEquals(registerPatientInfo.retrieveLastName(), newPatient.getLastName());
        Assertions.assertEquals(registerPatientInfo.retrievePHIN(), newPatient.getPHIN());
        Assertions.assertEquals(registerPatientInfo.retrievePMIN(), newPatient.getPMIN());
        Assertions.assertEquals(registerPatientInfo.retrieveGender(), newPatient.getGender());
        Assertions.assertEquals(registerPatientInfo.retrieveDateOfBirth(), newPatient.getDateOfBirth());
        Assertions.assertEquals(registerPatientInfo.retrieveLanguagePreference(), newPatient.getLanguage());
        Assertions.assertArrayEquals(registerPatientInfo.retrieveDrugAllergiesOrIntolerances(), newPatient.getDrugAllergiesOrIntolerances());
        Assertions.assertArrayEquals(registerPatientInfo.retrieveCurrentPrescriptionMedications(), newPatient.getCurrentPrescriptionMedications());
        Assertions.assertEquals(registerPatientInfo.retrieveAddress(), newPatient.getAddress());
    }

    @Then("a new address is created")
    public void a_new_address_is_created() {
        Assertions.assertNotNull(newPatient.getAddress());
    }

    @Then("the new address is initialized from the Register Patient DTO's address field") 
    public void the_new_address_is_initialized_from_the_Register_Patient_DTO_s_address_field(){
        Address addressRegisterPatientInfo = registerPatientInfo.retrieveAddress();
        Address addressPatient = newPatient.getAddress();
        Assertions.assertEquals(addressRegisterPatientInfo.getStreet(), addressPatient.getStreet());
        Assertions.assertEquals(addressRegisterPatientInfo.getCity(), addressPatient.getCity());
        Assertions.assertEquals(addressRegisterPatientInfo.getStreetNumber(), addressPatient.getStreetNumber());
        Assertions.assertEquals(addressRegisterPatientInfo.getPostalCode(), addressPatient.getPostalCode());
        Assertions.assertEquals(addressRegisterPatientInfo.getUnit(), addressPatient.getUnit());
    }

    @Then("the new address is linked to the new patient")
    public void the_new_address_is_linked_to_the_new_patient() {
        Assertions.assertEquals(registerPatientInfo.retrieveAddress(), newPatient.getAddress());
    }

    /*
     * Update Patient Steps
     */

    // Pharmacist logged in reused from Register Patient Steps

    @Given("the patient is already registered")
    public void the_patient_is_already_registered() {
        patient = StepsUtils.createPatient(patientManagementRepository);
        Assertions.assertTrue(patientManagementRepository.patientExists(patient.getPHIN()));
    }

    @Given("the provided updated patient information matches an existing patient")
    public void the_provided_updated_patient_information_matches_an_existing_patient() {
        updatePatientInfo = StepsUtils.setUpdatePatientInfo();
        Assertions.assertTrue(patientManagementRepository.patientExists(123));
    }

    @When("the application command updatePatientInformation is invoked")
    public void the_application_command_updatePatientInformation_is_invoked() {
        PatientManagementFacade patientManagementFacade = new PatientManagementFacadeImpl(patientManagementRepository, patientManagementFactory, domainEventEmitter);
        UpdatePatient updatePatientUseCase = new UpdatePatientImpl(patientManagementFacade);

        updatePatientUseCase.updatePatientInformation(patient.getPHIN(), updatePatientInfo);
    }

    @Then("the patient's information is modified according to the Update Patient Information DTO")
    public void the_patient_s_information_is_modified_according_to_the_Update_Patient_Information_DTO() {
        Patient updatedPatient = patientManagementRepository.getPatient(patient.getPHIN());
        Assertions.assertEquals(updatePatientInfo.getFirstname(), updatedPatient.getFirstName());
        Assertions.assertEquals(updatePatientInfo.getLastname(), updatedPatient.getLastName());
        Assertions.assertEquals(updatePatientInfo.getPMIN(), updatedPatient.getPMIN());
        Assertions.assertEquals(updatePatientInfo.getGender(), updatedPatient.getGender());
        Assertions.assertEquals(updatePatientInfo.getDateOfBirth(), updatedPatient.getDateOfBirth());
        Assertions.assertEquals(updatePatientInfo.getLanguagePreference(), updatedPatient.getLanguage());
        Assertions.assertArrayEquals(updatePatientInfo.getDrugAllergiesOrIntolerances(), updatedPatient.getDrugAllergiesOrIntolerances());
        Assertions.assertArrayEquals(updatePatientInfo.getCurrentPrescriptionMedications(), updatedPatient.getCurrentPrescriptionMedications());
        Assertions.assertEquals(updatePatientInfo.getAddress(), updatedPatient.getAddress());
    }



    /*
     * Create Prescription Steps
     */

    @Given("the Agent is logged into the system")
    public void the_Agent_is_logged_into_the_system() {
        agent = StepsUtils.createAgent(userManagementRepository);
        Assertions.assertNotNull(agent);
    }

    @Given("the patient exist in the system")
    public void the_patient_exist_in_the_system() {
        patient = StepsUtils.createPatient(patientManagementRepository);
        Assertions.assertTrue(patientManagementRepository.patientExists(patient.getPHIN()));
    }

    @Given("the prescriber is validated against a professional license registry")
    public void the_prescriber_is_validated_against_a_professional_license_registry() {
        Assertions.assertTrue(prescriberValidationService.validatePrescriber(123456789));
    }

    @Given("the prescription refers to a medicine DIN listed in the Health Canada’s Drug Product Database")
    public void the_prescription_refers_to_a_medicine_DIN_listed_in_the_Health_Canada_s_Drug_Product_Database() {
        Assertions.assertTrue(drugValidationService.medicationExists(987654321));
    }

    @When("the application command addPrescription is invoked")
    public void the_application_command_addPrescription_is_invoked() {
        PatientManagementFacade patientManagementFacade = new PatientManagementFacadeImpl(patientManagementRepository, patientManagementFactory, domainEventEmitter);
        PrescriptionManagementFacade prescriptionManagementFacade = new PrescriptionManagementFacadeImpl(prescriptionManagementRepository, domainEventEmitter, prescriptionManagementFactory);
        MedicationManagementFacade medicationManagementFacade = new MedicationManagementFacadeImpl(drugValidationService);
        PrescriberManagementFacade prescriberManagementFacade = new PrescriberManagementFacadeImpl(prescriberValidationService);
        createPrescriptionInfo = StepsUtils.setCreatePrescriptionDTO(patient, PrescriptionStatus.NEWLY_CREATED);


        CreatePrescriptionImpl createPrescriptionUseCase = new CreatePrescriptionImpl(
                patientManagementFacade,
                prescriberManagementFacade,
                medicationManagementFacade,
                prescriptionManagementFacade
        );

        createPrescriptionUseCase.addPrescription(
                patient.getPHIN(),
                987654321,
                createPrescriptionInfo,
                123456789
        );
    }

    @Then("a new prescription is created")
    public void a_new_prescription_is_created() {
        newPrescriptionID = domainEventEmitter.retrievePrescriptionCreatedEvent().getPrescriptionId();
        Assertions.assertNotNull(newPrescriptionID);
    }

    @Then("the new prescription is initialized from the Create Prescription DTO")
    public void the_new_prescription_is_initialized_from_the_Create_Prescription_DTO() {
        newPrescription = prescriptionManagementRepository.getPrescription(newPrescriptionID);

        Assertions.assertNotNull(newPrescription);
//        Assertions.assertEquals(createPrescriptionInfo.getPrescriptionId(), newPrescription.getPrescriptionId());
        Assertions.assertEquals(createPrescriptionInfo.getDrugId(), newPrescription.getDrugId());
        Assertions.assertEquals(createPrescriptionInfo.getDrugName(), newPrescription.getDrugName());
        Assertions.assertEquals(createPrescriptionInfo.getDrugStrength(), newPrescription.getDrugStrength());
        Assertions.assertEquals(createPrescriptionInfo.getDrugQuantity(), newPrescription.getDrugQuantity());
        Assertions.assertEquals(createPrescriptionInfo.getMethodOfAdministration(), newPrescription.getMethodOfAdministration());
        Assertions.assertEquals(createPrescriptionInfo.getFrequencyOfAdministration(), newPrescription.getFrequencyOfAdministration());
        Assertions.assertEquals(createPrescriptionInfo.getOtherOptionalConsiderations(), newPrescription.getOtherOptionalConsiderations());
        Assertions.assertEquals(createPrescriptionInfo.getRefillableType(), newPrescription.getRefillableType());
        Assertions.assertEquals(createPrescriptionInfo.getRefillCount(), newPrescription.getRefillCount());
        Assertions.assertEquals(createPrescriptionInfo.getPrescriptionStatus(), newPrescription.getPrescriptionStatus());
//        Assertions.assertEquals(createPrescriptionInfo.getLotNumber(), newPrescription.getLotNumber());
//        Assertions.assertEquals(createPrescriptionInfo.getExpiryDate(), newPrescription.getExpiryDate());
//        Assertions.assertEquals(createPrescriptionInfo.getPreparedBy(), newPrescription.getPreparedBy());
//        Assertions.assertEquals(createPrescriptionInfo.getVerifiedBy(), newPrescription.getVerifiedBy());
        Assertions.assertEquals(createPrescriptionInfo.getPatientPhin(), newPrescription.getPatientPHIN());
    }

    @Then("the new prescription is given a unique identifier")
    public void the_new_prescription_is_given_a_unique_identifier() {
        Assertions.assertNotNull(newPrescription.getPrescriptionId());
    }

    @Then("the new prescription status is set to \"Newly Created\"")
    public void the_new_prescription_status_is_set_to_Newly_Created() {
        Assertions.assertEquals("NEWLY_CREATED", newPrescription.getPrescriptionStatus().toString());
    }

    @Then("the new prescription is linked to the existing patient")
    public void the_new_prescription_is_linked_to_the_existing_patient() {
        Assertions.assertEquals(patient.getPHIN(), newPrescription.getPatientPHIN());
    }

    /*
     * Prepare Prescription Fill steps
     */

    @Given("there is an existing prescription pre id’ed by prescriptionId")
    public void there_is_an_existing_prescription_pre_id_ed_by_prescriptionId() {
        prescription = StepsUtils.createInitialPrescription(prescriptionManagementRepository, PrescriptionStatus.NEWLY_CREATED);
        Assertions.assertTrue(prescriptionManagementRepository.prescriptionExists(prescription.getPrescriptionId()));
    }

    @Given("the prescription status is \"newly created\"")
    public void the_prescription_status_is_newly_created() {
        Assertions.assertEquals("NEWLY_CREATED", prescriptionManagementRepository.getPrescriptionStatus(prescription.getPrescriptionId()).toString());
    }

    @Given("the agent id'ed correctly by username is authenticated and authorized")
    public void the_agent_id_ed_correctly_by_username_is_authenticated_and_authorized() {
        agent = StepsUtils.createAgent(userManagementRepository);
        Assertions.assertNotNull(agent);
    }

    @Given("the Fill Info DTO contains valid lot number and expiry date")
    public void the_Fill_Info_DTO_contains_valid_lot_number_and_expiry_date(){
        fillInfoDTO = StepsUtils.setFillInfoDTO();
        Assertions.assertNotNull(fillInfoDTO);
    }

    @When("the application command preparePrescriptionFill is invoked")
    public void the_application_command_preparePrescriptionFill_is_invoked() {
        PrescriptionManagementFacade prescriptionManagementFacade = new PrescriptionManagementFacadeImpl(prescriptionManagementRepository, domainEventEmitter, prescriptionManagementFactory);
        UserManagementFacade userManagementFacade = new UserManagementFacadeImpl(userManagementRepository, userManagementFactory, domainEventEmitter);

        PreparePrescriptionFill PickUpMedicineUseCase = new PreparePrescriptionFillImpl(prescriptionManagementFacade, userManagementFacade);
        PickUpMedicineUseCase.preparePrescriptionFill(prescription.getPrescriptionId(), fillInfoDTO, agent.getUsername());
    }

    @Then("the prescriptions status is updated to \"prepared\"")
    public void the_prescriptions_status_is_updated_to_prepared() {
        Assertions.assertEquals("PREPARED", prescriptionManagementRepository.getPrescriptionStatus(prescription.getPrescriptionId()).toString());
    }

    @Then("the prescription lotNumber and expirry date are updated corresponding to the Fill Info DTO")
    public void the_prescription_lotNumber_and_expirry_date_are_updated_corresponding_to_the_Fill_Info_DTO() {
        Prescription updatedPrescription = prescriptionManagementRepository.getPrescription(prescription.getPrescriptionId());
        Assertions.assertEquals(fillInfoDTO.getLotNumber(), updatedPrescription.getLotNumber());
        Assertions.assertEquals(fillInfoDTO.getExpiryDate(), updatedPrescription.getExpiryDate());
    }

    @Then("the prescription preparedBy is set to the agent's username")
    public void the_prescription_preparedBy_is_set_to_the_agent_s_username() {
        Prescription updatedPrescription = prescriptionManagementRepository.getPrescription(prescription.getPrescriptionId());
        Assertions.assertEquals(agent.getUsername(), updatedPrescription.getPreparedBy());
    }
    
    /*
     * Verify Prescription Fill Steps
     */

    @Given("there is an existing prescription pre ID’ed by prescriptionID")
    public void there_is_an_existing_prescription_pre_ID_ed_by_prescriptionID() {
        prescription = StepsUtils.createInitialPrescription(prescriptionManagementRepository, PrescriptionStatus.PREPARED);
        Assertions.assertTrue(prescriptionManagementRepository.prescriptionExists(prescription.getPrescriptionId()));
    }

    @Given("the prescription status is \"prepared\"")
    public void the_prescription_status_is_prepared() {
        Assertions.assertEquals("PREPARED", prescriptionManagementRepository.getPrescriptionStatus(prescription.getPrescriptionId()).toString());
    }

    @Given("the pharmacist id'ed correctly by username is authenticated and authorized")
    public void the_pharmacist_id_ed_correctly_by_username_is_authenticated_and_authorized() {
        pharmacist = StepsUtils.createPharmacist(userManagementRepository);
        Assertions.assertNotNull(pharmacist);
    }

    @When("the application command verifyPrescriptionFill is invoked")
    public void the_application_command_verifyPrescriptionFill_is_invoked() {
        PrescriptionManagementFacade prescriptionManagementFacade = new PrescriptionManagementFacadeImpl(prescriptionManagementRepository, domainEventEmitter, prescriptionManagementFactory);
        UserManagementFacade userManagementFacade = new UserManagementFacadeImpl(userManagementRepository, userManagementFactory, domainEventEmitter);

        PreparePrescriptionFill PickUpMedicineUseCase = new PreparePrescriptionFillImpl(prescriptionManagementFacade, userManagementFacade);
        PickUpMedicineUseCase.verifyPrescriptionFill(prescription.getPrescriptionId(), pharmacist.getUsername());
    }

    @Then("the prescriptions status is updated to \"verified\"")
    public void the_prescriptions_status_is_updated_to_verified() {
        Assertions.assertEquals("VERIFIED", prescriptionManagementRepository.getPrescriptionStatus(prescription.getPrescriptionId()).toString());
    }

    @Then("the prescription verifiedBy is set to the pharmacist's username")
    public void the_prescription_verifiedBy_is_set_to_the_pharmacist_s_username() {
        Prescription updatedPrescription = prescriptionManagementRepository.getPrescription(prescription.getPrescriptionId());
        Assertions.assertEquals(pharmacist.getUsername(), updatedPrescription.getVerifiedBy());
    }
    
    /*
     * Retrieve Prescription Steps
     */
    @Given("there is an existing prescription pre id’ed by prescriptionID")
    public void there_is_an_existing_prescription_pre_id_ed_by_prescriptionID() {
        prescription = StepsUtils.initiateExistingVerifiedPrescription(prescriptionManagementRepository);
        Assertions.assertTrue(prescriptionManagementRepository.prescriptionExists(prescription.getPrescriptionId()));
    }

    @Given("the prescription status is \"verified\"")
    public void the_prescription_status_is_verified() {
        Assertions.assertEquals("VERIFIED", prescriptionManagementRepository.getPrescriptionStatus(prescription.getPrescriptionId()).toString());
    }

    @Given("the pharmacist is authenticated")
    public void the_pharmacist_is_authenticated() {
        pharmacist = StepsUtils.createPharmacist(userManagementRepository);
        Assertions.assertNotNull(pharmacist);
    }

    @When("the application command retrievePrescription is invoked")
    public void the_application_command_retrievePrescription_is_invoked() {
        PrescriptionManagementFacade prescriptionManagementFacade = new PrescriptionManagementFacadeImpl(prescriptionManagementRepository, domainEventEmitter, prescriptionManagementFactory);
        PickUpMedicine PickUpMedicineUseCase = new PickUpMedicineImpl(prescriptionManagementFacade);
        PickUpMedicineUseCase.retrievePrescription(prescription.getPrescriptionId());
    }

    @Then("the prescriptions status is updated to \"retrieved\"")
    public void the_prescriptions_status_is_updated_to_retrieved() {
        Assertions.assertEquals("RETRIEVED", prescriptionManagementRepository.getPrescriptionStatus(prescription.getPrescriptionId()).toString());
    }

    /* 
     * Register Agent Steps
     */
    @Given("the administrator is logged and authenticated into the system")
    public void the_administrator_is_logged_and_authenticated_into_the_system() {
        administrator = StepsUtils.createAdministrator(userManagementRepository);
        Assertions.assertNotNull(administrator);
    }

    @Given("the agent does not already exist in the system")
    public void the_agent_does_not_already_exist_in_the_system() {
        registerAgentInfo = StepsUtils.setRegisterAgentDTO();
        Assertions.assertFalse(userManagementRepository.agentExists(registerAgentInfo.getUsername()));
    }

    @When("the application command registerAgent is invoked")
    public void the_application_command_registerAgent_is_invoked() {
        UserManagementFacade userManagementFacade = new UserManagementFacadeImpl(userManagementRepository, userManagementFactory, domainEventEmitter);
        RegisterAgent registerAgentUseCase = new RegisterAgentImpl(userManagementFacade);
        registerAgentUseCase.registerAgent(registerAgentInfo.getUsername(), registerAgentInfo);
    }

    @Then("a new agent is created")
    public void a_new_agent_is_created() {
        newAgentUsername = domainEventEmitter.retrieveAgentCreatedEvent().getAgentUsername();
        Assertions.assertNotNull(newAgentUsername);
    }

    @Then("the new agent is initialized from the Register Agent DTO")
    public void the_new_agent_is_initialized_from_the_Register_Agent_DTO() {
        newAgent = userManagementRepository.getAgent(newAgentUsername);

        Assertions.assertNotNull(newAgent);
        Assertions.assertEquals(registerAgentInfo.getUsername(), newAgent.getUsername());
        Assertions.assertEquals(registerAgentInfo.getFirstname(), newAgent.getFirstname());
        Assertions.assertEquals(registerAgentInfo.getLastname(), newAgent.getLastname());
        Assertions.assertEquals(registerAgentInfo.getEmail(), newAgent.getEmail());
        Assertions.assertNotNull(newAgent.getPassword());
    }

    @Then("the new agent is set to \"registered\"")
    public void the_new_agent_is_set_to_registered() {
        Assertions.assertTrue(userManagementRepository.getAgent(newAgentUsername).getIsActive());
    }

    /*
     * Unregister Agent Steps
     */

    // "the administrator is logged and authenticated into the system" reused from Register Agent Steps

    @Given("the agent exists id'ed by username")
    public void the_agent_exists_id_ed_by_username() {
        agent = StepsUtils.createAgent(userManagementRepository);
        Assertions.assertTrue(userManagementRepository.agentExists(agent.getUsername()));
    }

    @Given("the agent is active")
    public void the_agent_is_active() {
        Assertions.assertTrue(userManagementRepository.getAgent(agent.getUsername()).getIsActive());
    }

    @When("the application command unregisterAgent is invoked")
    public void the_application_command_unregisterAgent_is_invoked() {
        UserManagementFacade userManagementFacade = new UserManagementFacadeImpl(userManagementRepository, userManagementFactory, domainEventEmitter);
        UnregisterAgent unregisterAgentUseCase = new UnregisterAgentImpl(userManagementFacade);
        unregisterAgentUseCase.unregisterAgent(agent.getUsername());
    }

    @Then("the agent is set to inactive")
    public void the_agent_is_set_to_inactive() {
        Assertions.assertFalse(userManagementRepository.getAgent(agent.getUsername()).getIsActive());
    }

    /*
     * Update Agent Steps
     */

    // "the administrator is logged and authenticated into the system" reused from Register Agent Steps

    // "the agent exists id'ed by username" reused from Unregister Agent Steps

    // "the agent is active" reused from Unregister Agent Steps

    @Given("the provided updated agent information is valid")
    public void the_provided_updated_agent_information_is_valid() {
        updateAgentInfo = StepsUtils.setUpdateAgentDTO();
        Assertions.assertTrue(userManagementRepository.agentExists("Candy Kane"));
    }

    @When("the application command updateAgent is invoked")
    public void the_application_command_updateAgent_is_invoked() {
        UserManagementFacade userManagementFacade = new UserManagementFacadeImpl(userManagementRepository, userManagementFactory, domainEventEmitter);
        UpdateAgent updateAgentUseCase = new UpdateAgentImpl(userManagementFacade);
        updateAgentUseCase.updateAgent(agent.getUsername(), updateAgentInfo);
    }

    @Then("the agent's details are modified according to the Update Agent DTO")
    public void the_agent_s_details_are_modified_according_to_the_Update_Agent_DTO(){
        Agent updatedAgent = userManagementRepository.getAgent(agent.getUsername());
        Assertions.assertEquals(updateAgentInfo.getFirstname(), updatedAgent.getFirstname());
        Assertions.assertEquals(updateAgentInfo.getLastname(), updatedAgent.getLastname());
        Assertions.assertEquals(updateAgentInfo.getEmail(), updatedAgent.getEmail());
        Assertions.assertEquals(updateAgentInfo.getPassword(), updatedAgent.getPassword());
    }

    @After
    public void tearDown() {
    patientManagementFactory = new PatientManagementFactoryStub();
    patientManagementRepository = new PatientManagementRepositoryStub();
    patient = null;
    newPatientPHIN = null;
    newPatient = null;
    registerPatientInfo = null;
    updatePatientInfo = null;

    userManagementFactory = new UserManagementFactoryStub();
    UserManagementRepositoryStub userManagementRepository = new UserManagementRepositoryStub();
    Administrator administrator = null;
    Pharmacist pharmacist = null;
    Agent agent = null;
    String newAgentUsername = null;
    newAgent = null;
    registerAgentInfo = null;
    updateAgentInfo = null;

    prescriptionManagementFactory = new PrescriptionManagementFactoryStub();
    prescriptionManagementRepository = new PrescriptionManagementRepositoryStub();
    prescription = null;
    newPrescriptionID = null;
    newPrescription = null;
    createPrescriptionInfo = null;
    fillInfoDTO = null;

    domainEventEmitter = new DomainEventEmitterStub();
    drugValidationService = new DrugValidationServiceStub();
    prescriberValidationService = new PrescriberValidationServiceStub();
    }
}
