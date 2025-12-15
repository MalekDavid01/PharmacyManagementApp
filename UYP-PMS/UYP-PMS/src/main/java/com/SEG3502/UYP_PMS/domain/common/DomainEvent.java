package com.SEG3502.UYP_PMS.domain.common;

import java.util.Date;
import java.util.UUID;

public abstract class DomainEvent {
    private UUID id;
    private Date occurredOn;

    public DomainEvent() {
        this.id = UUID.randomUUID();
        this.occurredOn = new Date();
    }

    public DomainEvent(final UUID id, final Date occurredOn) {
        this.id = id;
        this.occurredOn = occurredOn;
    }
}
