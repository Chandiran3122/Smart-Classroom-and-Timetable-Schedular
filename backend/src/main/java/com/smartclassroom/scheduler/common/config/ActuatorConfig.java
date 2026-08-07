package com.smartclassroom.scheduler.common.config;

import org.springframework.boot.actuate.autoconfigure.endpoint.web.WebEndpointProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Minimal actuator endpoint configuration for health and metrics exposure.
 */
@Configuration
public class ActuatorConfig {

    @Bean
    @org.springframework.context.annotation.Primary
    @org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
    public WebEndpointProperties webEndpointProperties() {
        return new WebEndpointProperties();
    }
}
