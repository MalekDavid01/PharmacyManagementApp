package com.SEG3502.UYP_PMS.infrastructure.jpa.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.userManagement.AdministratorJpaEntity;

@Repository
public interface AdministratorJpaDao extends JpaRepository<AdministratorJpaEntity, String>{
    Optional<AdministratorJpaEntity> findByUserName(String userName);

    boolean existsByUserName(String userName);

    //boolean existsByUserNameAndRole(String userName, UserRoleJpa role);

    //Optional<AdminJpaEntity> findByUserNameAndRole(String userName, UserRoleJpa role);

    //List<AdminJpaEntity> findAllByRole(UserRoleJpa role);
} 
    


