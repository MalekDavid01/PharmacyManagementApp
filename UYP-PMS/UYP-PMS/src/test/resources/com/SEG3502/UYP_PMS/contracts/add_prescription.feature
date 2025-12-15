Feature: An Agent adding a prescription to a patient's profile

    Scenario: Agent successfully adds a new prescription to an existing patient's profile with valid details
        Given the Agent is logged into the system
        And the patient exist in the system
        And the prescriber is validated against a professional license registry
        And the prescription refers to a medicine DIN listed in the Health Canada’s Drug Product Database
        When the application command addPrescription is invoked
        Then a new prescription is created
        And the new prescription is initialized from the Create Prescription DTO
        And the new prescription is given a unique identifier
        And the new prescription status is set to "Newly Created"
        And the new prescription is linked to the existing patient