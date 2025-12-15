Feature: Pharmacist performs a clinical verification (checking for allergies, interactions, dosage accuracy, etc.) on a patient's prescription

    Scenario: Pharmacist successfully verifies a patient's prescription
        Given there is an existing prescription pre ID’ed by prescriptionID
        And the prescription status is "prepared"
        And the pharmacist id'ed correctly by username is authenticated and authorized
        When the application command verifyPrescriptionFill is invoked
        Then the prescriptions status is updated to "verified"
        And the prescription verifiedBy is set to the pharmacist's username