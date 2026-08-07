package com.smartclassroom.scheduler.common.audit;

import com.smartclassroom.scheduler.common.security.CurrentUserUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Supplies the current authenticated user as the audit owner.
 */
@Component
@RequiredArgsConstructor
public class AuditorAwareImpl implements AuditorAware<String> {

    private final CurrentUserUtil currentUserUtil;

    @Override
    public Optional<String> getCurrentAuditor() {
        return currentUserUtil.getCurrentUserId().or(() -> Optional.of("system"));
    }
}
