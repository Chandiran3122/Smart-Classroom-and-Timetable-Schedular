package com.smartclassroom.scheduler.modules.ai.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity for tracking AI token consumption and estimated costs per user/tenant.
 */
@Entity
@Table(name = "ai_token_usage")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AITokenUsageEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    @Column(name = "provider_name", nullable = false, length = 50)
    private String providerName;

    @Column(name = "prompt_tokens")
    private int promptTokens = 0;

    @Column(name = "completion_tokens")
    private int completionTokens = 0;

    @Column(name = "estimated_cost_usd")
    private double estimatedCostUsd = 0.0;
}
