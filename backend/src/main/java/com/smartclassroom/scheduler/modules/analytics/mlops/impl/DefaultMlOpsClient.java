package com.smartclassroom.scheduler.modules.analytics.mlops.impl;

import com.smartclassroom.scheduler.modules.analytics.mlops.MlOpsClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Default MLOps client stub implementation. Logs remote prediction calls.
 */
@Component
@Slf4j
public class DefaultMlOpsClient implements MlOpsClient {

    @Override
    public boolean isMlServiceAvailable() {
        return false; // Standalone Java heuristic mode active
    }

    @Override
    public Map<String, Object> predictRemote(String modelName, Map<String, Object> features) {
        log.info("[MLOPS CLIENT STUB] Remote prediction request modelName={} features={}", modelName, features);
        return Map.of("predictionScore", 0.88, "confidenceScore", 0.92);
    }
}
