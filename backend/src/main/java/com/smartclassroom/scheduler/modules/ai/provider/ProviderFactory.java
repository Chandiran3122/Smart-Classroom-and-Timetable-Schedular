package com.smartclassroom.scheduler.modules.ai.provider;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Factory for resolving AIProvider by requested name, falling back to Mock provider.
 */
@Component
@RequiredArgsConstructor
public class ProviderFactory {

    private final ProviderRegistry providerRegistry;

    public AIProvider getProviderOrDefault(String providerName) {
        if (providerName != null) {
            AIProvider provider = providerRegistry.getProvider(providerName).orElse(null);
            if (provider != null && provider.isAvailable()) {
                return provider;
            }
        }
        // Fallback to MOCK
        return providerRegistry.getProvider("MOCK")
                .orElseThrow(() -> new IllegalStateException("Default MOCK AI provider not registered"));
    }
}
