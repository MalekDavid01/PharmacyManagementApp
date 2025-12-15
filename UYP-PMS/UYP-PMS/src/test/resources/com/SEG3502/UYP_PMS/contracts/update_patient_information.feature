Feature: Update patient information

    Scenario: Pharmacist successfully updates an existing patient's information with valid details
        Given the pharmacist is logged into the system
        And the patient is already registered
        And the provided updated patient information matches an existing patient
        When the application command updatePatientInformation is invoked 
        Then the patient's information is modified according to the Update Patient Information DTO