/* DAO */
package com.SEG3502.UYP_PMS.infrastructure.jpa.dao;

import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.patientManagement.PatientJpaEntity;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientJpaDao extends JpaRepository<PatientJpaEntity, Long> {
    Optional<PatientJpaEntity> findByPhin(Long phin);
    boolean existsByPhin(Long phin);
}
