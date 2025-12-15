package com.SEG3502.UYP_PMS.domain.userManagement.facade;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;

public interface UserManagementFacade {
    public boolean agentExists(final String userName);
    public boolean agentIsActive(final String userName);
    public void setAgentStatusInactive(final String userName);
    public Agent createAgent(final RegisterAgentDTO registerAgentDTO);
    public boolean pharmacistExists(final String pharmacistUsername);
    public void updateAgent(final String agentUsername, final UpdateAgentDTO updateAgentDTO);
    public Agent getAgent(final String userName);
    public Pair<List<Agent>, List<Pharmacist>> getAllAgents();
    public Pharmacist createPharmacist(final RegisterPharmacistDTO registerPharmacistDTO);
    public void updatePassword(final String username, final String newPassword);
}
