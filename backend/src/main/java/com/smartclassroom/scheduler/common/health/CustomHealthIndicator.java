package com.smartclassroom.scheduler.common.health;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

/**
 * Custom health indicator template for platform readiness checks.
 */
@Component
public class CustomHealthIndicator implements HealthIndicator {

    @Override
    public Health health() {
        return Health.up()
                .withDetail("service", "smart-classroom-scheduler")
                .withDetail("status", "ready")
                .build();
    }
}
