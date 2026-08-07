package com.smartclassroom.scheduler.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

/**
 * Shared async executor for future email, notification, and integration processing.
 */
@Configuration
@EnableAsync
public class AsyncConfig {

    @Bean(name = "platformTaskExecutor")
    public Executor platformTaskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("platform-async-");
        executor.initialize();
        return executor;
    }
}
