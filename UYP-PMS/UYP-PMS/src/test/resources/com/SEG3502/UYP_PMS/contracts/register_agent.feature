Feature: Administrator registers a new agent and sets up their initial credentials for signing in to the system

    Scenario: Administrator successfully registers a new agent with valid details
        Given the administrator is logged and authenticated into the system
        And the agent does not already exist in the system
        When the application command registerAgent is invoked
        Then a new agent is created
        And the new agent is initialized from the Register Agent DTO
        And the new agent is set to "registered"