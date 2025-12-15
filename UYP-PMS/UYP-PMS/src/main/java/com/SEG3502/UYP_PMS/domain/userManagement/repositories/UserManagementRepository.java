package com.SEG3502.UYP_PMS.domain.userManagement.repositories;

import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.User;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;

public interface UserManagementRepository {
    User getUser(String userName);
    boolean userExists(String userName);

    public boolean agentExists(final String userName);
    public Agent getAgent(final String userName);
    public void save(final User user);
    public boolean agentIsActive(final String userName);
    public boolean pharmacistExists(final String pharmacistUsername);
    public Pair<List<Agent>, List<Pharmacist>> getAllAgents();
}
