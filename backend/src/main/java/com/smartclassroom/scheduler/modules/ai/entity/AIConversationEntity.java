package com.smartclassroom.scheduler.modules.ai.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity representing an AI conversation session.
 */
@Entity
@Table(name = "ai_conversations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AIConversationEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    @Column(name = "role_scope", nullable = false, length = 30)
    private String roleScope; // STUDENT, FACULTY, ADMIN, DEPT_HEAD, ACADEMIC_OFFICE

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "provider_name", nullable = false, length = 50)
    private String providerName = "MOCK";

    @Column(name = "total_prompt_tokens")
    private int totalPromptTokens = 0;

    @Column(name = "total_completion_tokens")
    private int totalCompletionTokens = 0;

    @Column(name = "status", length = 20)
    private String status = "ACTIVE"; // ACTIVE, ARCHIVED, EXPIRED
}
