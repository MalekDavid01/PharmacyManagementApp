package com.SEG3502.UYP_PMS.domain.userManagement.events;

import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;

import java.util.Date;
import java.util.UUID;

public class AgentUpdated extends DomainEvent {
    private final String agentUserName;

    public AgentUpdated(final Agent createdAgent) {
        super();
        this.agentUserName = createdAgent.getUsername();
    }

    public AgentUpdated(final UUID id, final Date date, final Agent createdAgent) {
        super(id, date);
        this.agentUserName = createdAgent.getUsername();
    }
}
