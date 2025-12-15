package com.SEG3502.UYP_PMS.application.usecases;

import com.SEG3502.UYP_PMS.application.dtos.responses.AgentViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.AgentsViewDTO;

public interface ViewAgent {
    public AgentViewDTO getAgent(String username);
    public AgentsViewDTO getAllAgents();
}
