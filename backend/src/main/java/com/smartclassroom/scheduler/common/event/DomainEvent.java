package com.smartclassroom.scheduler.common.event;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.Instant;

/**
 * Base event contract for future domain and integration events.
 */
@Getter
@RequiredArgsConstructor
public abstract class DomainEvent {
    private final Instant occurredAt = Instant.now();
}
