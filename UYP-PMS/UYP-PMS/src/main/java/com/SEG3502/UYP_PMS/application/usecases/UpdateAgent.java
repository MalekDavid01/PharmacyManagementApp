package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;

public interface UpdateAgent {
    public void updateAgent(final String agentUsername, final UpdateAgentDTO updateAgentDTO);
}
