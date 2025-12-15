package com.SEG3502.UYP_PMS.adapters.repositories;

import com.SEG3502.UYP_PMS.adapters.repositories.converters.UserJpaConverter;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Administrator;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.User;
import com.SEG3502.UYP_PMS.domain.userManagement.repositories.UserManagementRepository;
import com.SEG3502.UYP_PMS.infrastructure.jpa.dao.AdministratorJpaDao;
import com.SEG3502.UYP_PMS.infrastructure.jpa.dao.AgentJpaDao;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AdministratorJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AgentJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.UserRoleJpa;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserJpaAdapter implements UserManagementRepository {
    private final AdministratorJpaDao administratorDao;
    private final AgentJpaDao agentDao;
    private final UserJpaConverter converter;

    public UserJpaAdapter(
            AdministratorJpaDao administratorDao,
            AgentJpaDao agentDao,
            UserJpaConverter converter
    ) {
        this.administratorDao = administratorDao;
        this.agentDao = agentDao;
        this.converter = converter;
    }

    @Override
    public User getUser(String userName) {
        // 1) Try admin table
        Optional<AdministratorJpaEntity> adminJpa = administratorDao.findByUserName(userName);
        if (adminJpa.isPresent()) {
            return converter.convertAdminToModel(adminJpa.get());
        }

        // 2) Try agents table
        Optional<AgentJpaEntity> agentJpa = agentDao.findByUserName(userName);
        return agentJpa
                .map(converter::convertAgentToModel)
                .orElse(null);
    }

    @Override
    public boolean userExists(String userName) {
        return administratorDao.existsByUserName(userName)
                || agentDao.existsByUserName(userName);
    }

    @Override
    public boolean agentExists(final String userName){
        return agentDao.existsByUserNameAndRole(userName, UserRoleJpa.AGENT)
                || agentDao.existsByUserNameAndRole(userName, UserRoleJpa.PHARMACIST);
    }

    @Override
    public Agent getAgent(final String userName){
        
        /*Commented below, might not be needed */

        //Optional<AgentJpaEntity> userJpa = agentDao.findByUserNameAndRole(userName, UserRoleJpa.AGENT);
        // if (userJpa.isEmpty()) {
        //     userJpa = agentDao.findByUserNameAndRole(userName, UserRoleJpa.PHARMACIST);
        // }
        Optional<AgentJpaEntity> userJpa = agentDao.findByUserName(userName);

        return userJpa
                .map(converter::convertAgentToModel)
                .filter(u -> u instanceof Agent)
                .map(u -> (Agent) u)
                .orElse(null);
    }

     @Override
    public void save(User user) {
        if (user instanceof Administrator admin) {
            AdministratorJpaEntity jpa = converter.convertAdminToJpa(admin);
            administratorDao.save(jpa);
        } else {
            AgentJpaEntity jpa = converter.convertAgentToJpa(user);
            agentDao.save(jpa);
        }
    }

    @Override
    public boolean agentIsActive(String userName) {
        Agent agent = getAgent(userName);
        return agent != null && agent.getIsActive();
    }

    @Override
    public boolean pharmacistExists(String pharmacistUsername) {
        return agentDao.existsByUserNameAndRole(pharmacistUsername, UserRoleJpa.PHARMACIST);
    }

    public Pair<List<Agent>, List<Pharmacist>> getAllAgents(){
        List<AgentJpaEntity> agentJpas = agentDao.findAllByRole(UserRoleJpa.AGENT);
        List<AgentJpaEntity> pharmacistJpas = agentDao.findAllByRole(UserRoleJpa.PHARMACIST);


        List<Agent> agents = agentJpas.stream()
                .filter(AgentJpaEntity::isActive)
                .map(converter::convertAgentToModel)
                .filter(u -> u instanceof Agent)
                .map(u -> (Agent) u)
                .toList();

        List<Pharmacist> pharmacists = pharmacistJpas.stream()
                .filter(AgentJpaEntity::isActive)
                .map(converter::convertAgentToModel)
                .filter(u -> u instanceof Pharmacist)
                .map(u -> (Pharmacist) u)
                .toList();

        return Pair.of(agents,pharmacists);
    }

}
