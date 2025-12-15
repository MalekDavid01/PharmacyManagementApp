package com.SEG3502.UYP_PMS.application.usecases.implementation;

import com.SEG3502.UYP_PMS.application.dtos.responses.AgentViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.AgentsViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.PharmacistViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.converters.AgentViewConverter;
import com.SEG3502.UYP_PMS.application.dtos.responses.converters.PharmacistViewConverter;
import com.SEG3502.UYP_PMS.application.usecases.ViewAgent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.facade.UserManagementFacade;
import org.apache.commons.lang3.tuple.Pair;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ViewAgentImpl implements ViewAgent {
    private final UserManagementFacade userManagementFacade;

    private final AgentViewConverter agentViewConverter = Mappers.getMapper(AgentViewConverter.class);
    private final PharmacistViewConverter pharmacistViewConverter = Mappers.getMapper(PharmacistViewConverter.class);

    public ViewAgentImpl(
            UserManagementFacade userManagementFacade
    ){
        this.userManagementFacade = userManagementFacade;
    }

    @Override
    public AgentViewDTO getAgent(String username) {
        final Agent agent = userManagementFacade.getAgent(username);
        final AgentViewDTO agentViewDTO = agentViewConverter.convertToView(agent);
        return agentViewDTO;
    }

    @Override
    public AgentsViewDTO getAllAgents() {
        final Pair<List<Agent>, List<Pharmacist>> agents = userManagementFacade.getAllAgents();

        List<Agent> agentsList = agents.getLeft();
        List<Pharmacist> pharmacistList = agents.getRight();

        AgentViewDTO[] agentViewDTOS = new AgentViewDTO[agentsList.size()];
        PharmacistViewDTO[] pharmacistViewDTOS = new PharmacistViewDTO[pharmacistList.size()];

        for(int i = 0; i < agentsList.size(); i++){
            agentViewDTOS[i] = agentViewConverter.convertToView(agentsList.get(i));
        }

        for(int i = 0; i < pharmacistList.size(); i++){
            pharmacistViewDTOS[i] = pharmacistViewConverter.convertToView(pharmacistList.get(i));
        }
        return new AgentsViewDTO(agentViewDTOS, pharmacistViewDTOS);
    }
}
