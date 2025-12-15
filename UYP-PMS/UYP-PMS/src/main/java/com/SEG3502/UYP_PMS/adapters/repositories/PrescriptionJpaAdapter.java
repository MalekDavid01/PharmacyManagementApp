package com.SEG3502.UYP_PMS.adapters.repositories;

import com.SEG3502.UYP_PMS.adapters.repositories.converters.PrescriptionJpaConverter;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.Prescription;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.entities.PrescriptionStatus;
import com.SEG3502.UYP_PMS.domain.prescriptionManagement.repositories.PrescriptionManagementRepository;
import com.SEG3502.UYP_PMS.infrastructure.jpa.dao.PrescriptionJpaDao;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.prescriptionManagement.PrescriptionJpaEntity;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PrescriptionJpaAdapter implements PrescriptionManagementRepository {
    private final PrescriptionJpaDao prescriptionDao;
    private final PrescriptionJpaConverter converter;

    //DI
    public PrescriptionJpaAdapter(PrescriptionJpaDao prescriptionDao, PrescriptionJpaConverter converter) {
        this.prescriptionDao = prescriptionDao;
        this.converter = converter;
    }

    @Override
    public boolean prescriptionExists(long prescriptionId){
        return prescriptionDao.existsByPrescriptionId(prescriptionId);
    }

    @Override
    public Prescription getPrescription(long prescriptionId){
        Optional<PrescriptionJpaEntity> prescriptionJpa = prescriptionDao.findByPrescriptionId(prescriptionId);
        return prescriptionJpa
                .map(converter::convertToModel)
                .orElse(null);
    }

    @Override
    public PrescriptionStatus getPrescriptionStatus(long prescriptionId){
        return prescriptionDao.findPrescriptionStatusById(prescriptionId);
    }

    @Override
    public Prescription save(Prescription prescription){
        PrescriptionJpaEntity prescriptionJpa = converter.convertToJpa(prescription);
        final PrescriptionJpaEntity createdPrescription = prescriptionDao.save(prescriptionJpa);

        return this.converter.convertToModel(createdPrescription);
    }

    @Override
    public int getNumberPrescription(long DIN, Date startDate, Date endDate) {
        return prescriptionDao.countByDrugAndDateRange(DIN, startDate, endDate);
    }

    @Override
    public int getTotalQuantityPrescribed(long DIN, Date startDate, Date endDate) {
        return prescriptionDao.sumQuantityByDrugAndDateRange(DIN, startDate, endDate);
    }

    public List<Prescription> getPatientPrescriptions(long PHIN) {
        return prescriptionDao.findByPatientPHIN(PHIN)
                .stream()
                .map(converter::convertToModel)
                .collect(Collectors.toList());
    }

    @Override
    public List<Prescription> getPrescriptionsByStatus(PrescriptionStatus prescriptionStatus) {
        return prescriptionDao.findByPrescriptionStatus(prescriptionStatus)
                .stream()
                .map(converter::convertToModel)
                .collect(Collectors.toList());
    }

}
