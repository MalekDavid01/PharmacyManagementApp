package com.SEG3502.UYP_PMS.infrastructure.jpa.dao;

import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AgentJpaEntity;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.UserRoleJpa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AgentJpaDao extends JpaRepository<AgentJpaEntity, String> {

    Optional<AgentJpaEntity> findByUserName(String userName);

    boolean existsByUserName(String userName);

    boolean existsByUserNameAndRole(String userName, UserRoleJpa role);

    Optional<AgentJpaEntity> findByUserNameAndRole(String userName, UserRoleJpa role);

    List<AgentJpaEntity> findAllByRole(UserRoleJpa role);
}
