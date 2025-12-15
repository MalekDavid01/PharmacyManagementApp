Feature: Agent prepares the required quantity of medicine for a patient's prescription

    Scenario: Agent successfully prepares the required quantity of drugs for a patient's prescription
        Given there is an existing prescription pre id’ed by prescriptionId
        And the prescription status is "newly created"
        And the agent id'ed correctly by username is authenticated and authorized
        And the Fill Info DTO contains valid lot number and expiry date
        When the application command preparePrescriptionFill is invoked
        Then the prescriptions status is updated to "prepared"
        And the prescription lotNumber and expirry date are updated corresponding to the Fill Info DTO
        And the prescription preparedBy is set to the agent's username