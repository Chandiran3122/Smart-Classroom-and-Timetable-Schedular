package com.smartclassroom.scheduler.modules.timetable.conflict.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.timetable.conflict.dto.*;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ConflictDetectionService;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ConflictRepairService;
import com.smartclassroom.scheduler.modules.timetable.conflict.service.ScheduleComparisonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/conflicts")
@Tag(name = "Enterprise Conflict Management", description = "Endpoints for real-time conflict detection, severity categorization, auto-repair, and schedule version comparison")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class EnterpriseConflictController {

    private final ConflictDetectionService detectionService;
    private final ConflictRepairService repairService;
    private final ScheduleComparisonService comparisonService;

    public EnterpriseConflictController(ConflictDetectionService detectionService,
                                        ConflictRepairService repairService,
                                        ScheduleComparisonService comparisonService) {
        this.detectionService = detectionService;
        this.repairService = repairService;
        this.comparisonService = comparisonService;
    }

    @PostMapping("/detect")
    @Operation(summary = "Detect real-time conflicts for a timetable")
    public ResponseEntity<ApiResponse<ConflictResponseDto>> detectConflicts(@Valid @RequestBody ConflictRequest request) {
        return ResponseEntity.ok(ApiResponse.success(detectionService.detectConflicts(request), "Conflict scan completed", null));
    }

    @GetMapping("/summary/{timetableId}")
    @Operation(summary = "Get conflict summary and health score for a timetable")
    public ResponseEntity<ApiResponse<ConflictSummaryResponse>> getSummary(@PathVariable String timetableId) {
        return ResponseEntity.ok(ApiResponse.success(detectionService.getConflictSummary(timetableId), "Summary retrieved", null));
    }

    @PostMapping("/repair")
    @Operation(summary = "Execute targeted conflict repair strategy")
    public ResponseEntity<ApiResponse<RepairResponseDto>> executeRepair(@Valid @RequestBody RepairRequestDto request) {
        return ResponseEntity.ok(ApiResponse.success(repairService.executeRepair(request), "Conflict repair executed", null));
    }

    @PostMapping("/auto-repair/{timetableId}")
    @Operation(summary = "Automatically repair all resolvable conflicts for a timetable")
    public ResponseEntity<ApiResponse<RepairResponseDto>> autoRepair(@PathVariable String timetableId) {
        return ResponseEntity.ok(ApiResponse.success(repairService.autoRepairAll(timetableId), "Auto-repair executed", null));
    }

    @GetMapping("/compare/{timetableId}")
    @Operation(summary = "Compare two timetable schedule versions")
    public ResponseEntity<ApiResponse<ScheduleComparisonDto>> compareSchedules(
            @PathVariable String timetableId,
            @RequestParam String originalVersionId,
            @RequestParam String targetVersionId) {
        return ResponseEntity.ok(ApiResponse.success(comparisonService.compareSchedules(timetableId, originalVersionId, targetVersionId), "Comparison generated", null));
    }
}
