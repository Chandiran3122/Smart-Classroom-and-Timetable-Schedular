package com.smartclassroom.scheduler.modules.ai.rag.impl;

import com.smartclassroom.scheduler.modules.ai.rag.CitationModel;
import com.smartclassroom.scheduler.modules.ai.rag.EmbeddingService;
import com.smartclassroom.scheduler.modules.ai.rag.Retriever;
import com.smartclassroom.scheduler.modules.ai.rag.VectorStore;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * In-memory stub vector store and retriever for RAG pipeline testing.
 */
@Component
@Slf4j
public class InMemoryVectorStore implements VectorStore, EmbeddingService, Retriever {

    private final List<CitationModel> citations = new ArrayList<>();

    public InMemoryVectorStore() {
        citations.add(CitationModel.builder()
                .documentId("doc-1")
                .title("Academic Timetable Regulations Policy 2026")
                .contentSnippet("Maximum daily consecutive teaching hours for faculty is capped at 4 hours.")
                .relevanceScore(0.95)
                .build());
        citations.add(CitationModel.builder()
                .documentId("doc-2")
                .title("Student Attendance Requirement Guidelines")
                .contentSnippet("Minimum overall attendance threshold for semester exam eligibility is 75%.")
                .relevanceScore(0.91)
                .build());
    }

    @Override
    public void storeVector(String id, float[] embedding, String content, String metadata) {
        log.info("InMemoryVectorStore storing vector id={}", id);
    }

    @Override
    public List<CitationModel> searchSimilar(float[] queryEmbedding, int topK) {
        return citations.subList(0, Math.min(topK, citations.size()));
    }

    @Override
    public float[] embedText(String text) {
        return new float[]{0.1f, 0.2f, 0.3f, 0.4f, 0.5f};
    }

    @Override
    public List<CitationModel> retrieveRelevantContext(String query, int topK) {
        log.info("InMemoryVectorStore retrieving context for query: '{}'", query);
        if (query != null && (query.contains("policy") || query.contains("rule") || query.contains("attendance"))) {
            return searchSimilar(embedText(query), topK);
        }
        return Collections.emptyList();
    }
}
