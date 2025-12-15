package com.SEG3502.UYP_PMS.adapters.repositories.converters;

import com.SEG3502.UYP_PMS.domain.patientManagement.entities.Patient;
import com.SEG3502.UYP_PMS.infrastructure.jpa.entities.patientManagement.PatientJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.Arrays;
import java.util.stream.Collectors;

/* this class was made abstract instead of interface to be able to deal with conversion methods.
 * alternative is to use interface and use the default methods that interface allows
 */
@Mapper(componentModel = "spring")
public abstract class PatientJpaConverter {

    /* Method to convert the Domain object into the JPA Entity */
    @Mappings({
        @Mapping(source = "PHIN", target = "phin"),
        @Mapping(source = "PMIN", target = "pmin"),
        @Mapping( //
                target = "drugAllergiesOrIntolerances",
                expression = "java(stringArrayToString(patient.getDrugAllergiesOrIntolerances()))"
        ),
        @Mapping(
                target = "currentPrescriptionMedications",
                expression = "java(longArrayToString(patient.getCurrentPrescriptionMedications()))"
        )
    })
    public abstract PatientJpaEntity convertToJpa(Patient patient);


    /* Method to convert the JPA Entity back to the Domain object */
    @Mappings({
        @Mapping(source = "phin", target = "PHIN"),
        @Mapping(source = "pmin", target = "PMIN"),
        @Mapping(
                target = "drugAllergiesOrIntolerances",
                expression = "java(stringToStringArray(patientJpa.getDrugAllergiesOrIntolerances()))"
        ),
        @Mapping(
                target = "currentPrescriptionMedications",
                expression = "java(stringToLongArray(patientJpa.getCurrentPrescriptionMedications()))"
        )
    })
    public abstract Patient convertToModel(PatientJpaEntity patientJpa);


    /* Conversion methods for changing between array-string and long-string */
    public String stringArrayToString(String[] value) {
        if (value == null) return null;
        return String.join(",", value);
    }

    public String[] stringToStringArray(String value) {
        if (value == null || value.isEmpty()) return null;
        return value.split(",");
    }

    public String longArrayToString(long[] value) {
        if (value == null) return null;
        return Arrays.stream(value)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));
    }

    public long[] stringToLongArray(String value) {
        if (value == null || value.isEmpty()) return null;
        return Arrays.stream(value.split(","))
                .mapToLong(Long::parseLong)
                .toArray();
    }
}