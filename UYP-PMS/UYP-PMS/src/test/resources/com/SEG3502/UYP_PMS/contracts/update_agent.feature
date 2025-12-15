Feature: Allow an administrator to update an existing agent's details

    Scenario: Administrator successfully updates an existing agent's details with valid information
        Given the administrator is logged and authenticated into the system
        And the agent exists id'ed by username
        And the agent is active
        And the provided updated agent information is valid
        When the application command updateAgent is invoked
        Then the agent's details are modified according to the Update Agent DTO