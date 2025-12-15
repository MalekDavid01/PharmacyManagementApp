package com.SEG3502.UYP_PMS.domain.userManagement.facade.implementation;

import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterAgentDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.RegisterPharmacistDTO;
import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;
import com.SEG3502.UYP_PMS.application.services.DomainEventEmitter;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.events.AgentCreated;
import com.SEG3502.UYP_PMS.domain.userManagement.events.AgentUnRegistered;
import com.SEG3502.UYP_PMS.domain.userManagement.events.AgentUpdated;
import com.SEG3502.UYP_PMS.domain.userManagement.events.PharmacistCreated;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import com.SEG3502.UYP_PMS.domain.userManagement.factories.UserManagementFactory;
import com.SEG3502.UYP_PMS.domain.userManagement.repositories.UserManagementRepository;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserManagementFacadeImpl implements UserManagementFacade {
    private final UserManagementRepository userManagementRepository;
    private final UserManagementFactory userManagementFactory;
    private final DomainEventEmitter  domainEventEmitter;

    public UserManagementFacadeImpl(
            final UserManagementRepository userManagementRepository,
            final UserManagementFactory  userManagementFactory,
            final DomainEventEmitter domainEventEmitter
    ) {
        this.userManagementRepository = userManagementRepository;
        this.userManagementFactory = userManagementFactory;
        this.domainEventEmitter = domainEventEmitter;
    }

    @Override
    public boolean agentExists(final String userName) {
        final boolean agentExists = this.userManagementRepository.agentExists(userName);

        return agentExists;
    }

    @Override
    public boolean agentIsActive(final String userName) {
        final boolean isActive = this.userManagementRepository.agentIsActive(userName);

        return isActive;
    }

    @Override
    public void setAgentStatusInactive(final String userName) {
        final Agent agent = this.userManagementRepository.getAgent(userName);

        agent.setAgentStatusInactive();

        this.userManagementRepository.save(agent);

        this.domainEventEmitter.emit(
                new AgentUnRegistered(agent)
        );
    }

    @Override
    public Agent createAgent(final RegisterAgentDTO registerAgentDTO) {
        final Agent agent = this.userManagementFactory.createAgent(registerAgentDTO);

        this.userManagementRepository.save(agent);

        this.domainEventEmitter.emit(
                new AgentCreated(agent)
        );
        return agent;
    }

    @Override
    public boolean pharmacistExists(String pharmacistUsername) {
        final boolean pharmacistExists = this.userManagementRepository.pharmacistExists(pharmacistUsername);

        return pharmacistExists;
    }

    @Override
    public void updateAgent(String agentUsername, UpdateAgentDTO updateAgentDTO) {
        final Agent agent = this.userManagementRepository.getAgent(agentUsername);

        agent.update(updateAgentDTO);

        this.userManagementRepository.save(agent);

        this.domainEventEmitter.emit(
            new AgentUpdated(agent)
        );
    }

    @Override
    public Agent getAgent(String userName) {
        Agent agent = userManagementRepository.getAgent(userName);

        return agent;
    }

    @Override
    public Pair<List<Agent>, List<Pharmacist>> getAllAgents() {
        return userManagementRepository.getAllAgents();
    }

    @Override
    public Pharmacist createPharmacist(RegisterPharmacistDTO registerPharmacistDTO) {
        final Pharmacist pharmacist = this.userManagementFactory.createPharmacist(registerPharmacistDTO);

        this.userManagementRepository.save(pharmacist);

        this.domainEventEmitter.emit(
                new PharmacistCreated(pharmacist)
        );
        return pharmacist;
    }

    @Override
    public void updatePassword(String agentUsername, String newPassword){
        final Agent agent = this.userManagementRepository.getAgent(agentUsername);

        agent.updatePassword(newPassword);
        agent.setMustChangePassword();

        this.userManagementRepository.save(agent);

        this.domainEventEmitter.emit(
                new AgentUpdated(agent)
        );
    }
}
