package com.smartclassroom.scheduler.modules.ai.service;

import com.smartclassroom.scheduler.modules.ai.dto.ProviderStatusResponse;

/**
 * Service interface for querying AI provider status.
 */
public interface ProviderService {
    ProviderStatusResponse getProviderStatus();
}
