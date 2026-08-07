package com.smartclassroom.scheduler.modules.analytics.mlops;

import java.util.Map;

/**
 * Client interface for integration with external Python ML Microservices or MLOps platforms (gRPC/REST).
 */
public interface MlOpsClient {
    boolean isMlServiceAvailable();
    Map<String, Object> predictRemote(String modelName, Map<String, Object> features);
}
