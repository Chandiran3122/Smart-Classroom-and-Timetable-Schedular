package com.smartclassroom.scheduler.modules.analytics.recommendation;

import com.smartclassroom.scheduler.modules.analytics.dto.RecommendationResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;

/**
 * Core engine dispatching recommendation generation requests to matching role strategies.
 */
@Component
@Slf4j
public class RecommendationEngine {

    private final Map<String, RecommendationStrategy> strategyMap;

    public RecommendationEngine(List<RecommendationStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(toMap(s -> s.getRecipientType().toUpperCase(), identity(), (s1, s2) -> s1));
    }

    public List<RecommendationResponse> generate(String tenantId, String recipientId, String recipientType, String category) {
        log.info("RecommendationEngine generating for type={} recipientId={}", recipientType, recipientId);
        RecommendationStrategy strategy = strategyMap.get(recipientType.toUpperCase());
        if (strategy != null) {
            return strategy.generateRecommendations(tenantId, recipientId, category);
        }
        return Collections.emptyList();
    }
}
