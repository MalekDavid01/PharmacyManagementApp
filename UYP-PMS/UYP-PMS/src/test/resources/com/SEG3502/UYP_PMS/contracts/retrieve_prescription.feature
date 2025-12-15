Feature: Patient picks up their drug prescriptions

    Scenario: Patient successfully retrieves their drug prescriptions
        Given there is an existing prescription pre id’ed by prescriptionID
        And the prescription status is "verified"
        And the pharmacist is authenticated
        When the application command retrievePrescription is invoked
        Then the prescriptions status is updated to "retrieved"