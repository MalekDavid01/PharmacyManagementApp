package com.SEG3502.UYP_PMS.domain.userManagement.events;

import com.SEG3502.UYP_PMS.application.services.DomainEventEmitter;
import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;

import java.util.Date;
import java.util.UUID;

public class AgentCreated extends DomainEvent {
    private final String agentUserName;

    public AgentCreated(final Agent createdAgent) {
        super();
        this.agentUserName = createdAgent.getUsername();
    }

    public AgentCreated(final UUID id, final Date date, final Agent createdAgent) {
        super(id, date);
        this.agentUserName = createdAgent.getUsername();
    }

    public String getAgentUsername() {
        return agentUserName;
    }
}
