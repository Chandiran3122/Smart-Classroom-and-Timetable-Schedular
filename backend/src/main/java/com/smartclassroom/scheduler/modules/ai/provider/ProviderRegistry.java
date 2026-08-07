package com.smartclassroom.scheduler.modules.ai.provider;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

/**
 * Registry storing all registered AIProvider beans.
 */
@Component
public class ProviderRegistry {

    private final Map<String, AIProvider> providerMap;

    public ProviderRegistry(List<AIProvider> providers) {
        this.providerMap = providers.stream()
                .collect(toMap(p -> p.getProviderName().toUpperCase(), identity(), (p1, p2) -> p1));
    }

    public Optional<AIProvider> getProvider(String name) {
        if (name == null) return Optional.empty();
        return Optional.ofNullable(providerMap.get(name.toUpperCase()));
    }

    public List<AIProvider> getAllProviders() {
        return List.copyOf(providerMap.values());
    }
}
