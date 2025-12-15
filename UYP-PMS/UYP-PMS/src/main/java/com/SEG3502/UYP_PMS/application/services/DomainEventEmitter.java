package com.SEG3502.UYP_PMS.application.services;

import com.SEG3502.UYP_PMS.domain.common.DomainEvent;

public interface DomainEventEmitter {
    public void emit(DomainEvent event);
}
