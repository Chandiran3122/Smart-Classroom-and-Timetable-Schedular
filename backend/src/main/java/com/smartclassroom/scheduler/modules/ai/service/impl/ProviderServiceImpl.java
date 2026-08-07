package com.smartclassroom.scheduler.modules.ai.service.impl;

import com.smartclassroom.scheduler.modules.ai.dto.ProviderStatusResponse;
import com.smartclassroom.scheduler.modules.ai.dto.ProviderStatusResponse.ProviderInfoDto;
import com.smartclassroom.scheduler.modules.ai.provider.AIProvider;
import com.smartclassroom.scheduler.modules.ai.provider.ProviderRegistry;
import com.smartclassroom.scheduler.modules.ai.service.ProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation querying registered AI provider statuses.
 */
@Service
@RequiredArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRegistry providerRegistry;

    @Override
    public ProviderStatusResponse getProviderStatus() {
        List<ProviderInfoDto> infos = providerRegistry.getAllProviders().stream()
                .map(p -> ProviderInfoDto.builder()
                        .name(p.getProviderName())
                        .isAvailable(p.isAvailable())
                        .isDefault("MOCK".equals(p.getProviderName()))
                        .description(p.getProviderName() + " AI Model Provider")
                        .build())
                .collect(Collectors.toList());

        return ProviderStatusResponse.builder()
                .activeProvider("MOCK")
                .providers(infos)
                .build();
    }
}
