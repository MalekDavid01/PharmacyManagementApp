package com.SEG3502.UYP_PMS.domain.userManagement.events;

import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;
import com.SEG3502.UYP_PMS.domain.userManagement.entities.Pharmacist;

import java.util.Date;
import java.util.UUID;

public class PharmacistCreated extends DomainEvent {
    private final String pharmacistUserName;

    public PharmacistCreated(final Pharmacist createdPharmacist) {
        super();
        this.pharmacistUserName = createdPharmacist.getUsername();
    }

    public PharmacistCreated(final UUID id, final Date date, final Pharmacist createdPharmacist) {
        super(id, date);
        this.pharmacistUserName = createdPharmacist.getUsername();
    }

    public String getPharmacistUsername() {
        return pharmacistUserName;
    }
}