package com.smartclassroom.scheduler.modules.ai.rag;

import java.util.List;

/**
 * Interface for retrieving relevant knowledge citations for RAG prompt augmentation.
 */
public interface Retriever {
    List<CitationModel> retrieveRelevantContext(String query, int topK);
}
