Feature: Pharmacist registers a new patient

    Scenario: Pharmacist successfully registers a new patient with valid details and signed consent form, and a new address
        Given the pharmacist is logged into the system
        And the provided patient information doesn't match an existing patient
        When the application command registerPatient is invoked
        Then a new patient is created
        And the new patient is initialized from the Register Patient DTO
        And a new address is created
        And the new address is initialized from the Register Patient DTO's address field
        And the new address is linked to the new patient