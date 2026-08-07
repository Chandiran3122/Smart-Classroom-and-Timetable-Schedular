package com.smartclassroom.scheduler.modules.scheduling.controller;

import com.smartclassroom.scheduler.modules.scheduling.entity.RuleConfigurationEntity;
import com.smartclassroom.scheduler.modules.scheduling.service.RuleConfigurationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scheduling/rules")
@RequiredArgsConstructor
@Tag(name = "AI Rule Configurations & Constraint Builder", description = "Endpoints for defining hard and soft scheduling constraint weights")
public class RuleConfigurationController {

    private final RuleConfigurationService ruleService;

    @GetMapping
    @Operation(summary = "Get all scheduling constraint rules for a tenant")
    public ResponseEntity<List<RuleConfigurationEntity>> getRules(@RequestParam String tenantId) {
        return ResponseEntity.ok(ruleService.getRulesByTenant(tenantId));
    }

    @PostMapping
    @Operation(summary = "Save or update a scheduling constraint rule configuration")
    public ResponseEntity<RuleConfigurationEntity> saveRule(@RequestBody RuleConfigurationEntity rule) {
        return ResponseEntity.ok(ruleService.saveOrUpdateRule(rule));
    }

    @PatchMapping("/{ruleId}/toggle")
    @Operation(summary = "Enable or disable a specific scheduling rule")
    public ResponseEntity<RuleConfigurationEntity> toggleRule(@PathVariable String ruleId, @RequestParam boolean enabled) {
        return ResponseEntity.ok(ruleService.toggleRuleStatus(ruleId, enabled));
    }
}
