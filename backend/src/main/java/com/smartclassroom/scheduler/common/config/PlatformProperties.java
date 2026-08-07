package com.smartclassroom.scheduler.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Centralized properties for platform-level configuration.
 */
@Component
@ConfigurationProperties(prefix = "platform")
@Getter
@Setter
public class PlatformProperties {
    private String environment = "dev";
    private boolean secureHeadersEnabled = true;
    private boolean auditEnabled = true;
}
