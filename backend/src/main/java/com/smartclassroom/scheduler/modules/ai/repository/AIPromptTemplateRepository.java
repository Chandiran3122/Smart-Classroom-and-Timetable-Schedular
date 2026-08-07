package com.smartclassroom.scheduler.modules.ai.repository;

import com.smartclassroom.scheduler.modules.ai.entity.AIPromptTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AIPromptTemplateRepository extends JpaRepository<AIPromptTemplateEntity, String> {
    List<AIPromptTemplateEntity> findByTenantIdAndIsDeletedFalse(String tenantId);
    Optional<AIPromptTemplateEntity> findByTenantIdAndRoleScopeAndIsActiveTrueAndIsDeletedFalse(
            String tenantId, String roleScope);
}
