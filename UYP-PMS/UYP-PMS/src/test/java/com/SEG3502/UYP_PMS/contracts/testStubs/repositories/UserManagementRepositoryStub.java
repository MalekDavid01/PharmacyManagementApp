package com.SEG3502.UYP_PMS.contracts.testStubs.repositories;

import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.User;
import com.SEG3502.UYP_PMS.domain.userManagement.repositories.UserManagementRepository;
import org.apache.commons.lang3.tuple.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserManagementRepositoryStub implements UserManagementRepository {
    private Map<String, User> users = new HashMap<>();

    public User getUser(String userName) {
        if (!users.containsKey(userName))
            return null;
        if (!users.get(userName).getClass().equals(Agent.class))
            return null;

        return users.get(userName);
    }

    public boolean userExists(String userName) {
        return users.containsKey(userName);
    }

    @Override
    public boolean agentExists(String userName) { return users.containsKey(userName); }

    @Override
    public Agent getAgent(String userName) {
        if (!users.containsKey(userName))
            return null;
        if (!users.get(userName).getClass().equals(Agent.class))
            return null;

        return (Agent) users.get(userName);
    }

    public void save(User user) {
        users.put(user.getUsername(), user);
    }

    public boolean agentIsActive(final String userName) {
        if (!users.containsKey(userName)) return false;
        if (!users.get(userName).getClass().equals(Agent.class)) return false;
        return ((Agent)users.get(userName)).getIsActive();
    }

    @Override
    public boolean pharmacistExists(String pharmacistUsername) {
        return users.containsKey(pharmacistUsername) && users.get(pharmacistUsername).getClass().equals(Pharmacist.class);
    }

    @Override
    public Pair<List<Agent>, List<Pharmacist>> getAllAgents() {
        List<Agent> agents = new ArrayList<>(users.size());
        int i = 0;
        for (String username: users.keySet()){
            Agent agent = (Agent) users.get(username);
            agents.add(i, agent);
            i++;
        }
        return null;
    }
}
