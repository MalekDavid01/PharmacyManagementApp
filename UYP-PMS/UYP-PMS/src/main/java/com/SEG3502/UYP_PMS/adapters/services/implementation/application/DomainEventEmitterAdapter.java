package com.SEG3502.UYP_PMS.adapters.services.implementation.application;

import com.SEG3502.UYP_PMS.application.services.DomainEventEmitter;
import com.SEG3502.UYP_PMS.domain.common.DomainEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
public class DomainEventEmitterAdapter implements DomainEventEmitter {
    private final ApplicationEventPublisher applicationEventPublisher;

    public DomainEventEmitterAdapter(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public void emit(DomainEvent event) {
        this.applicationEventPublisher.publishEvent(event);
    }
}
