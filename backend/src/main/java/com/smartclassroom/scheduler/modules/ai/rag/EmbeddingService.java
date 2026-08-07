package com.smartclassroom.scheduler.modules.ai.rag;

/**
 * Interface for generating text embeddings.
 */
public interface EmbeddingService {
    float[] embedText(String text);
}
