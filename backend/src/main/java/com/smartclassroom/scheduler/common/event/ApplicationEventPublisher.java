package com.smartclassroom.scheduler.common.event;

import org.springframework.stereotype.Component;

/**
 * Thin wrapper around Spring's application event publisher for platform events.
 */
@Component
public class ApplicationEventPublisher {

    private final org.springframework.context.ApplicationEventPublisher springPublisher;

    public ApplicationEventPublisher(org.springframework.context.ApplicationEventPublisher springPublisher) {
        this.springPublisher = springPublisher;
    }

    public void publishDomainEvent(Object event) {
        springPublisher.publishEvent(event);
    }
}
