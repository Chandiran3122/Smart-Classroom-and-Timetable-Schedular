package com.smartclassroom.scheduler.modules.scheduling.service;

import com.smartclassroom.scheduler.modules.scheduling.entity.RuleConfigurationEntity;
import com.smartclassroom.scheduler.modules.scheduling.repository.RuleConfigurationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RuleConfigurationService {

    private final RuleConfigurationRepository ruleRepository;

    @Transactional(readOnly = true)
    public List<RuleConfigurationEntity> getRulesByTenant(String tenantId) {
        return ruleRepository.findByTenantId(tenantId);
    }

    @Transactional(readOnly = true)
    public List<RuleConfigurationEntity> getActiveRules(String tenantId) {
        return ruleRepository.findByTenantIdAndIsEnabledTrue(tenantId);
    }

    @Transactional
    public RuleConfigurationEntity saveOrUpdateRule(RuleConfigurationEntity rule) {
        return ruleRepository.save(rule);
    }

    @Transactional
    public RuleConfigurationEntity toggleRuleStatus(String ruleId, boolean enabled) {
        RuleConfigurationEntity rule = ruleRepository.findById(ruleId)
                .orElseThrow(() -> new IllegalArgumentException("Rule configuration not found with ID: " + ruleId));
        rule.setIsEnabled(enabled);
        return ruleRepository.save(rule);
    }
}
