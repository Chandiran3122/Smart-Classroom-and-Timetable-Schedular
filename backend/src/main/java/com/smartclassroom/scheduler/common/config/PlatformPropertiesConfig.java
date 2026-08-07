package com.smartclassroom.scheduler.common.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Enables platform configuration property binding.
 */
@Configuration
@EnableConfigurationProperties(PlatformProperties.class)
public class PlatformPropertiesConfig {
}
