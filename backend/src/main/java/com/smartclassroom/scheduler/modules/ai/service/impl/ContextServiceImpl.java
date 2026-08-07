package com.smartclassroom.scheduler.modules.ai.service.impl;

import com.smartclassroom.scheduler.modules.ai.rag.CitationModel;
import com.smartclassroom.scheduler.modules.ai.rag.Retriever;
import com.smartclassroom.scheduler.modules.ai.service.ContextService;
import com.smartclassroom.scheduler.modules.ai.service.PromptService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation assembling system prompt, role context, and retrieved RAG document citations.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class ContextServiceImpl implements ContextService {

    private final PromptService promptService;
    private final Retriever retriever;

    @Override
    public String buildContextWindow(String tenantId, String userId, String roleScope, String query) {
        StringBuilder context = new StringBuilder();
        String systemPrompt = promptService.buildSystemPrompt(tenantId, roleScope);
        context.append("SYSTEM: ").append(systemPrompt).append("\n\n");

        List<CitationModel> citations = retriever.retrieveRelevantContext(query, 2);
        if (!citations.isEmpty()) {
            context.append("KNOWLEDGE CITATIONS:\n");
            for (CitationModel citation : citations) {
                context.append("- [").append(citation.getTitle()).append("]: ")
                        .append(citation.getContentSnippet()).append("\n");
            }
            context.append("\n");
        }

        context.append("USER ROLE: ").append(roleScope != null ? roleScope : "STUDENT").append("\n");
        context.append("USER ID: ").append(userId).append("\n");
        return context.toString();
    }
}
