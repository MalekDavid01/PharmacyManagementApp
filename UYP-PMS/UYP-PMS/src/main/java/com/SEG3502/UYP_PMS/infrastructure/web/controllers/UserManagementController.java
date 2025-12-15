package com.SEG3502.UYP_PMS.infrastructure.web.controllers;


import com.SEG3502.UYP_PMS.application.dtos.responses.AgentViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.AgentsViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.PasswordViewDTO;
import com.SEG3502.UYP_PMS.application.dtos.responses.PharmacistViewDTO;
import com.SEG3502.UYP_PMS.application.usecases.*;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.usermanagement.RegisterAgentWebDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.usermanagement.RegisterPharmacistWebDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.dtos.usermanagement.UpdateAgentInformationWebDTO;
import com.SEG3502.UYP_PMS.infrastructure.web.mappers.usermanagement.RegisterAgentMapper;
import com.SEG3502.UYP_PMS.infrastructure.web.mappers.usermanagement.RegisterPharmacistMapper;
import com.SEG3502.UYP_PMS.infrastructure.web.mappers.usermanagement.UpdateAgentInformationMapper;
import org.mapstruct.factory.Mappers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.apache.commons.lang3.tuple.Pair;

@RestController
@RequestMapping("/usermanagement")
public class UserManagementController {
    final RegisterAgent registerAgent;
    final UpdateAgent updateAgent;
    final UnregisterAgent unregisterAgent;
    final ViewAgent viewAgent;
    final RegisterPharmacist registerPharmacist;

    final RegisterAgentMapper registerAgentMapper = Mappers.getMapper(RegisterAgentMapper.class);
    final UpdateAgentInformationMapper updateAgentInformationMapper = Mappers.getMapper(UpdateAgentInformationMapper.class);
    final RegisterPharmacistMapper registerPharmacistMapper = Mappers.getMapper(RegisterPharmacistMapper.class);

    UserManagementController(
            final RegisterAgent registerAgent,
            final UpdateAgent updateAgent,
            final UnregisterAgent unregisterAgent,
            final ViewAgent viewAgent,
            final RegisterPharmacist registerPharmacist
    ){
        this.registerAgent = registerAgent;
        this.updateAgent = updateAgent;
        this.unregisterAgent = unregisterAgent;
        this.viewAgent = viewAgent;
        this.registerPharmacist = registerPharmacist;
    }

    @PostMapping("/createagent")
    public ResponseEntity<PasswordViewDTO> createAgent(@RequestBody final RegisterAgentWebDTO registerAgentWebDTO){
        Agent agent = this.registerAgent.registerAgent(
                registerAgentWebDTO.getUsername(),
                registerAgentMapper.toRegisterAgentDTO(registerAgentWebDTO)
        );

        return ResponseEntity.ok(new PasswordViewDTO(agent.getPassword()));
    }

    @PostMapping("/createpharmacist")
    public ResponseEntity<PasswordViewDTO> createPharmacist(@RequestBody final RegisterPharmacistWebDTO registerPharmacistWebDTO){
        Pharmacist pharmacist = this.registerPharmacist.registerPharmacist(
                registerPharmacistWebDTO.getUsername(),
                registerPharmacistMapper.toRegisterPharmacistDTO(registerPharmacistWebDTO)
        );

        return ResponseEntity.ok(new PasswordViewDTO(pharmacist.getPassword()));
    }

    @PatchMapping("/updateagent/{username}")
    public ResponseEntity<Void> updateAgent(@PathVariable final String username, @RequestBody final UpdateAgentInformationWebDTO updateAgentInformationWebDTO){
        this.updateAgent.updateAgent(
                username,
                updateAgentInformationMapper.toUpdateAgentInformationDTO(updateAgentInformationWebDTO)
        );

        return ResponseEntity.ok().build();
    }

    @PatchMapping("/unregisteragent/{username}")
    public ResponseEntity<Void> unregisterAgent(@PathVariable final String username){
        this.unregisterAgent.unregisterAgent(
                username
        );

        return ResponseEntity.ok().build();
    }

    @GetMapping("/getallagent")
    public ResponseEntity<AgentsViewDTO> getAllAgent(){
        final AgentsViewDTO agentsViewDTOS = this.viewAgent.getAllAgents();

        return ResponseEntity.ok(agentsViewDTOS);
    }

    @GetMapping("/getagent/{username}")
    public ResponseEntity<AgentViewDTO> getAgent(@PathVariable final String username){
        final AgentViewDTO agentViewDTO = this.viewAgent.getAgent(
                username
        );

        return ResponseEntity.ok(agentViewDTO);
    }

}
