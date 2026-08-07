package com.smartclassroom.scheduler.modules.ai.rag;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Citation DTO representing a retrieved document reference.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CitationModel {
    private String documentId;
    private String title;
    private String contentSnippet;
    private double relevanceScore;
}
