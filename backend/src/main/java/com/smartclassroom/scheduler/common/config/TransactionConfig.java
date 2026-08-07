package com.smartclassroom.scheduler.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Enables declarative transaction management with platform-wide defaults.
 */
@Configuration
@EnableTransactionManagement
public class TransactionConfig {
}
