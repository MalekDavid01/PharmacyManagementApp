package com.SEG3502.UYP_PMS.adapters.repositories.converters;

import com.SEG3502.UYP_PMS.domain.userManagement.entities.Administrator;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Agent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.User;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AdministratorJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AgentJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.UserRoleJpa;
import org.springframework.stereotype.Component;


@Component
public class UserJpaConverter {
    /*Admin */
    public Administrator convertAdminToModel(AdministratorJpaEntity jpa) {
        if (jpa == null) return null;

        return new Administrator(
                jpa.getUserName(),
                jpa.getFirstName(),
                jpa.getLastName(),
                jpa.getEmail(),
                jpa.getPassword()
        );
    }

    public AdministratorJpaEntity convertAdminToJpa(Administrator admin) {
        if (admin == null) return null;

        return new AdministratorJpaEntity(
                admin.getUsername(),
                admin.getFirstname(),
                admin.getLastname(),
                admin.getEmail(),
                admin.getPassword()
        );
    }


    /*Agent + Pharmacist*/
    public User convertAgentToModel(AgentJpaEntity jpa){
        if (jpa == null){
            return null;
        }

        String username = jpa.getUserName();
        String firstname = jpa.getFirstName();
        String lastname = jpa.getLastName();
        String email = jpa.getEmail();
        String password = jpa.getPassword();
        UserRoleJpa role = jpa.getRole();
        boolean isActive = jpa.isActive();

        switch (role){
            case PHARMACIST:
                Pharmacist pharmacist = new Pharmacist(username, firstname,lastname, email, password);
                if (!isActive){ //if in db was set to inactive then the domain model would be set as inactive
                    pharmacist.setAgentStatusInactive();
                }
                return pharmacist;
            case AGENT:
            default:
                Agent agent = new Agent(username, firstname,lastname, email, password);
                if (!isActive){ //if in db was set to inactive then the domain model would be set as inactive
                    agent.setAgentStatusInactive();
                }
                return agent;
        }
    }

    public AgentJpaEntity convertAgentToJpa(User user){
        if (user == null){
            return null;
        }

        String username = user.getUsername();
        String firstname = user.getFirstname();
        String lastname = user.getLastname();
        String email = user.getEmail();
        String password = user.getPassword();
        UserRoleJpa role;
        boolean isActive = true;
        boolean mustChangePassword = true;

        if (user instanceof Pharmacist pharmacist) {
            role = UserRoleJpa.PHARMACIST;
            isActive = pharmacist.getIsActive();
            mustChangePassword = pharmacist.getIsMustChangePassword();
        } else if (user instanceof Agent agent) {
            role = UserRoleJpa.AGENT;
            isActive = agent.getIsActive();
            mustChangePassword = agent.getIsMustChangePassword();
        } else {
            role = UserRoleJpa.ADMINISTRATOR;
            isActive = true; // admins always active in DB model
            mustChangePassword = false; // admins don't need to change their password
        }

        return new AgentJpaEntity(
                username,
                firstname,
                lastname,
                email,
                password,
                role,
                isActive,
                mustChangePassword
        );
    }
}
