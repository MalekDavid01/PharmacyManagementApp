package com.SEG3502.UYP_PMS.application.dtos.responses;

public class AgentsViewDTO {
    private AgentViewDTO[] agents;
    private PharmacistViewDTO[] pharmacists;

    public AgentsViewDTO(AgentViewDTO[] agents, PharmacistViewDTO[] pharmacists) {
        this.agents = agents;
        this.pharmacists = pharmacists;
    }

    public AgentViewDTO[] getAgents() {
        return agents;
    }

    public PharmacistViewDTO[] getPharmacists() {
        return pharmacists;
    }
}
