package com.SEG3502.UYP_PMS.infrastructure.jpa.dao;

import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.prescriptionManagement.PrescriptionJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Date;
import java.util.Optional;

@Repository
public interface PrescriptionJpaDao extends JpaRepository<PrescriptionJpaEntity, Integer> {
    //    void save(Prescription prescription); -- already implemented in super class

    // check if prescription exists in db
    boolean existsByPrescriptionId(long prescriptionId); //if it doesnt work then remove and use the default existsById method

    //get prescription of id == prescriptionId
    Optional<PrescriptionJpaEntity> findByPrescriptionId(long prescriptionId);

    // get status of prescription using id == prescriptionId
    @Query("SELECT p.prescriptionStatus FROM PrescriptionJpaEntity p WHERE p.prescriptionId = :prescriptionId")
    PrescriptionStatus findPrescriptionStatusById(@Param("prescriptionId") long prescriptionId);


    //get all the prescriptions belonging to a specific patient
    List<PrescriptionJpaEntity> findByPatientPHIN(long patientPhin);

    //get all the prescriptions of a certain status
    List<PrescriptionJpaEntity> findByPrescriptionStatus(PrescriptionStatus status);

    @Query("""
            SELECT COUNT(p)
            FROM PrescriptionJpaEntity p
            WHERE p.drugId = :din
                AND p.prescriptionDate BETWEEN :startDate AND :endDate
            """)
    int countByDrugAndDateRange(long din, Date startDate, Date endDate);

    @Query("""
            SELECT COALESCE(SUM(p.drugQuantity),0)
            FROM PrescriptionJpaEntity p
            WHERE p.drugId = :din
               AND p.prescriptionDate BETWEEN :startDate AND :endDate
            """)
    int sumQuantityByDrugAndDateRange(long din, Date startDate, Date endDate);
}
