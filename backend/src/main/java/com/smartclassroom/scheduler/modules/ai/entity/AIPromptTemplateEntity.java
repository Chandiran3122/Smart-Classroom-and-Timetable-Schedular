package com.smartclassroom.scheduler.modules.ai.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity for system and role-based AI prompt templates.
 */
@Entity
@Table(name = "ai_prompt_templates")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AIPromptTemplateEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "template_name", nullable = false)
    private String templateName;

    @Column(name = "role_scope", nullable = false, length = 30)
    private String roleScope; // STUDENT, FACULTY, ADMIN, DEPT_HEAD, ACADEMIC_OFFICE

    @Lob
    @Column(name = "template_body", nullable = false)
    private String templateBody;

    @Column(name = "placeholders_json", columnDefinition = "TEXT")
    private String placeholdersJson;

    @Column(name = "prompt_version")
    private int promptVersion = 1;

    @Column(name = "is_active")
    private boolean isActive = true;

    @Column(name = "created_by", length = 36)
    private String createdBy;
}
