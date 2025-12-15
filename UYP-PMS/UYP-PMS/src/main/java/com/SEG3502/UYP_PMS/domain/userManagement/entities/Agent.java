package com.SEG3502.UYP_PMS.domain.userManagement.entities;

import com.SEG3502.UYP_PMS.application.dtos.queries.UpdateAgentDTO;

public class Agent extends User {
    private boolean isActive;
    private boolean mustChangePassword;

    public Agent(
        String username,
        String firstname,
        String lastname,
        String email,
        String password
    ) {
        super(username, firstname, lastname, email, password);
        this.isActive = true;
        this.mustChangePassword = true;
    }

    public void setAgentStatusInactive() {
        this.isActive = false;
    }
    public void setMustChangePassword(){
        this.mustChangePassword = false;
    }

    public void update(final UpdateAgentDTO updateAgentDTO) {
        this.firstname = updateAgentDTO.getFirstname();
        this.lastname = updateAgentDTO.getLastname();
        this.email = updateAgentDTO.getEmail();
        this.password = updateAgentDTO.getPassword();
    }

    public void updatePassword(String password){
        this.password = password;
    }

    // Getters
    public boolean getIsActive() {
        return this.isActive;
    }
    public boolean getIsMustChangePassword(){
        return this.mustChangePassword;
    }
}
