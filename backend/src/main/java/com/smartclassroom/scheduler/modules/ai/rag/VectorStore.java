package com.smartclassroom.scheduler.modules.ai.rag;

import java.util.List;

/**
 * Interface for vector store operations in RAG pipeline.
 */
public interface VectorStore {
    void storeVector(String id, float[] embedding, String content, String metadata);
    List<CitationModel> searchSimilar(float[] queryEmbedding, int topK);
}
