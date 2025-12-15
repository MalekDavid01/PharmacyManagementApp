package com.SEG3502.UYP_PMS.infrastructure.security;

import com.SEG3502.UYP_PMS.infrastructure.jpa.dao.AdministratorJpaDao;
import com.SEG3502.UYP_PMS.infrastructure.jpa.dao.AgentJpaDao;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AdministratorJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AgentJpaEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AdministratorJpaDao administratorDao;
    private final AgentJpaDao agentDao;

    public UserDetailsServiceImpl(AdministratorJpaDao administratorDao,
                                  AgentJpaDao agentDao) {
        this.administratorDao = administratorDao;
        this.agentDao = agentDao;
    }

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // 1) Agents & pharmacists
        AgentJpaEntity agent = agentDao.findByUserName(username).orElse(null);
        if (agent != null) {
            return UserDetailsImpl.buildFromAgentEntity(agent);
        }

        // 2) Admins
        AdministratorJpaEntity admin = administratorDao.findByUserName(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: " + username));

        return UserDetailsImpl.buildFromAdministratorEntity(admin);
    }

    /*ORIGINAL */
    // private final AgentJpaDao userRepository;

    // public UserDetailsServiceImpl(AgentJpaDao userRepository) {
    //     this.userRepository = userRepository;
    // }

    // @Override
    // @Transactional
    // public UserDetails loadUserByUsername(String username)
    //         throws UsernameNotFoundException {

    //     AgentJpaEntity user = userRepository.findByUserName(username)
    //             .orElseThrow(() ->
    //                     new UsernameNotFoundException("User not found: " + username));

    //     return UserDetailsImpl.build(user);
    // }
}
