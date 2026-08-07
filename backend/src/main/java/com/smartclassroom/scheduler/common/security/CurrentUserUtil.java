package com.smartclassroom.scheduler.common.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Utility for accessing the currently authenticated principal.
 */
@Component
public class CurrentUserUtil {

    public Optional<String> getCurrentUserId() {
        return getPrincipal()
                .map(principal -> principal instanceof com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails customUserDetails
                        ? customUserDetails.getId()
                        : principal.getUsername());
    }

    public Optional<String> getCurrentUsername() {
        return getPrincipal().map(UserDetails::getUsername);
    }

    public Optional<Authentication> getAuthentication() {
        return Optional.ofNullable(SecurityContextHolder.getContext().getAuthentication());
    }

    public boolean isAuthenticated() {
        return getAuthentication().map(Authentication::isAuthenticated).orElse(false);
    }

    private Optional<UserDetails> getPrincipal() {
        return getAuthentication()
                .map(Authentication::getPrincipal)
                .filter(UserDetails.class::isInstance)
                .map(UserDetails.class::cast);
    }
}
