package com.smartclassroom.scheduler.modules.ai.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

/**
 * Entity representing an individual message inside an AI conversation session.
 */
@Entity
@Table(name = "ai_messages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class AIMessageEntity extends BaseEntity {

    @Column(name = "conversation_id", nullable = false, length = 36)
    private String conversationId;

    @Column(name = "sender_type", nullable = false, length = 20)
    private String senderType; // USER, ASSISTANT, SYSTEM, TOOL

    @Lob
    @Column(name = "content", nullable = false)
    private String content;

    @Column(name = "prompt_tokens")
    private int promptTokens = 0;

    @Column(name = "completion_tokens")
    private int completionTokens = 0;

    @Column(name = "tool_calls_json", columnDefinition = "TEXT")
    private String toolCallsJson;

    @Column(name = "latency_ms")
    private long latencyMs = 0;
}
