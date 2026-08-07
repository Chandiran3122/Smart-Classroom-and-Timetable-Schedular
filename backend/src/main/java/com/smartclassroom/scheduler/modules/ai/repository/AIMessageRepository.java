package com.smartclassroom.scheduler.modules.ai.repository;

import com.smartclassroom.scheduler.modules.ai.entity.AIMessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AIMessageRepository extends JpaRepository<AIMessageEntity, String> {
    List<AIMessageEntity> findByConversationIdAndIsDeletedFalseOrderByCreatedAtAsc(String conversationId);
}
