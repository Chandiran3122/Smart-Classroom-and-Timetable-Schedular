package com.smartclassroom.scheduler.common.security;

/**
 * Central constants for reusable security behavior.
 */
public final class SecurityConstants {

    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String BEARER_PREFIX = "Bearer ";
    public static final String ROLE_PREFIX = "ROLE_";
    public static final String CLAIM_ROLES = "roles";
    public static final String CLAIM_TENANT_ID = "tenantId";
    public static final String CLAIM_EMAIL = "email";
    public static final String REQUEST_ID_HEADER = "X-Request-ID";

    private SecurityConstants() {
    }
}
