package com.SEG3502.UYP_PMS.infrastructure.security;

import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AdministratorJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AgentJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.UserRoleJpa;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UserDetailsImpl implements UserDetailsExtended {

    private final String username;
    private final String password;
    private final boolean enabled;
    private final boolean mustChangePassword;

    private final Collection<? extends GrantedAuthority> authorities;

    public UserDetailsImpl(String username,
                           String password,
                           boolean enabled,
                           boolean mustChangePassword,
                           Collection<? extends GrantedAuthority> authorities) {
        this.username = username;
        this.password = password;
        this.enabled = enabled;
        this.mustChangePassword = mustChangePassword;
        this.authorities = authorities;
    }

    /*ORIGINAL */
    // public static UserDetailsImpl build(AgentJpaEntity user) {
    //     UserRoleJpa role = user.getRole();

    //     List<GrantedAuthority> authorities =
    //             List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));

    //     return new UserDetailsImpl(
    //             user.getUserName(),
    //             user.getPassword(),
    //             user.isActive(),
    //             user.mustChangePassword(),
    //             authorities
    //     );
    // }
    
    /** Build UserDetailsImpl from an AGENT or PHARMACIST row */
    public static UserDetailsImpl buildFromAgentEntity(AgentJpaEntity agent) {
        UserRoleJpa role = agent.getRole();

        List<GrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));

        return new UserDetailsImpl(
                agent.getUserName(),
                agent.getPassword(),
                agent.isActive(),
                agent.mustChangePassword(),
                authorities
        );
    }

    /** Build UserDetailsImpl from an ADMINISTRATOR row */
    public static UserDetailsImpl buildFromAdministratorEntity(AdministratorJpaEntity admin) {

        List<GrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority("ROLE_ADMINISTRATOR"));

        return new UserDetailsImpl(
                admin.getUserName(),
                admin.getPassword(),
                true,   // admins always enabled
                false,  // admins never have mustChangePassword flag
                authorities
        );
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public boolean isMustChangePassword(){
        return mustChangePassword;
    }
}
