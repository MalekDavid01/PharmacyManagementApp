package com.SEG3502.UYP_PMS.adapters.repositories;

import com.SEG3502.UYP_PMS.adapters.repositories.converters.PatientJpaConverter;
import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.domain.patientManagement.repositories.PatientManagementRepository;
import com.SEG3502.UYP_PMS.infrastructure.jpa.dao.PatientJpaDao;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.patientManagement.PatientJpaEntity;
//import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PatientJpaAdapter implements PatientManagementRepository {

    private final PatientJpaDao patientDao;
    private final PatientJpaConverter converter;

    public PatientJpaAdapter(PatientJpaDao patientDao, PatientJpaConverter converter) {
        this.patientDao = patientDao;
        this.converter = converter;
    }

    @Override
    public boolean patientExists(long PHIN) {
        return patientDao.existsByPhin(PHIN);
    }

    @Override
    public Patient getPatient(long PHIN) {
        Optional<PatientJpaEntity> patientJpa = patientDao.findByPhin(PHIN);
        return patientJpa
                .map(converter::convertToModel)
                .orElse(null);
    }

    @Override
    public void save(Patient patient) {
        PatientJpaEntity patientJpa = converter.convertToJpa(patient);
        patientDao.save(patientJpa);
    }

    /* BELOW IS SIMILAR TO HOW THE PROF DID IT, NOT PROPER Dependency Injection */
    //    private PatientJpaDao patientDao;
    //    PatientJpaConverter converter = Mappers.getMapper(PatientJpaConverter.class);
    //
    //    @Override
    //    public boolean patientExists(long PHIN){
    //        return patientDao.existsByPhin(PHIN);
    //    }
    //
    //    @Override
    //    public Patient getPatient(long PHIN){
    //        Optional<PatientJpaEntity> patientJpa = patientDao.findByPhin(PHIN);
    //        return patientJpa.map(converter::convertToModel).orElse(null);
    //    }
    //
    //    @Override
    //    public void save(Patient patient) {
    //        PatientJpaEntity patientJpa = converter.convertToJpa(patient);
    //        patientDao.save(patientJpa);
    //    }
}
