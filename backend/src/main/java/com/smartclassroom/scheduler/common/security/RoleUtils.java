package com.smartclassroom.scheduler.common.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Arrays;
import java.util.Collection;

/**
 * Helper methods for role-based checks.
 */
public final class RoleUtils {

    private RoleUtils() {
    }

    public static boolean hasRole(Authentication authentication, String roleName) {
        return hasAnyRole(authentication, roleName);
    }

    public static boolean hasAnyRole(Authentication authentication, String... roleNames) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        return authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .map(authority -> authority.startsWith(SecurityConstants.ROLE_PREFIX) ? authority.substring(SecurityConstants.ROLE_PREFIX.length()) : authority)
                .anyMatch(role -> Arrays.asList(roleNames).contains(role));
    }
}
