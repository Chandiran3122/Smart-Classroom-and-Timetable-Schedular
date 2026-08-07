package com.smartclassroom.scheduler.modules.auth.entity;

/**
 * Enterprise User Status Enum representing lifecycle and security states.
 */
public enum UserStatus {
    ACTIVE,
    INACTIVE,
    LOCKED,
    PENDING_VERIFICATION,
    SUSPENDED
}
