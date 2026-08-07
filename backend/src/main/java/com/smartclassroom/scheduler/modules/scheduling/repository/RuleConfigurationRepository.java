package com.smartclassroom.scheduler.modules.scheduling.repository;

import com.smartclassroom.scheduler.modules.scheduling.entity.RuleConfigurationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RuleConfigurationRepository extends JpaRepository<RuleConfigurationEntity, String> {
    List<RuleConfigurationEntity> findByTenantId(String tenantId);
    List<RuleConfigurationEntity> findByTenantIdAndIsEnabledTrue(String tenantId);
    Optional<RuleConfigurationEntity> findByTenantIdAndRuleCode(String tenantId, String ruleCode);
}
