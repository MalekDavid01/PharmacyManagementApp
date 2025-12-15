Feature: Administrator deactivates an existing agent, preventing them from signing in to the system

    Scenario: Administrator successfully deactivates an existing agent
        Given the administrator is logged and authenticated into the system
        And the agent exists id'ed by username
        And the agent is active
        When the application command unregisterAgent is invoked
        Then the agent is set to inactive