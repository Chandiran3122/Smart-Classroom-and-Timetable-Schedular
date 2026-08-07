package com.smartclassroom.scheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Main Application Class for AI-Powered Smart Classroom & Timetable Scheduler Backend.
 * Enables Spring Boot Autoconfiguration, Asynchronous Execution, and Scheduled Tasks.
 */
@SpringBootApplication
@EnableAsync
@EnableScheduling
public class SmartSchedulerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartSchedulerApplication.class, args);
    }
}
