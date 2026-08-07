package com.smartclassroom.scheduler.modules.timetable.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.timetable.dto.ConflictResponse;
import com.smartclassroom.scheduler.modules.timetable.service.ConflictService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/timetables/conflicts")
@Tag(name = "Conflict Detection Engine", description = "Endpoints for detecting faculty, room, section, batch, equipment, and student conflicts in a timetable")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
public class ConflictController {

    private final ConflictService conflictService;

    public ConflictController(ConflictService conflictService) {
        this.conflictService = conflictService;
    }

    @PostMapping("/{timetableId}/detect")
    @Operation(summary = "Run full conflict detection scan on a timetable")
    public ResponseEntity<ApiResponse<List<ConflictResponse>>> detectConflicts(@PathVariable String timetableId) {
        List<ConflictResponse> conflicts = conflictService.detectConflicts(timetableId);
        String msg = conflicts.isEmpty() ? "No conflicts detected — timetable is clean" : conflicts.size() + " conflict(s) detected";
        return ResponseEntity.ok(ApiResponse.success(conflicts, msg, null));
    }

    @GetMapping("/{timetableId}")
    @Operation(summary = "Get all previously detected conflicts for a timetable")
    public ResponseEntity<ApiResponse<List<ConflictResponse>>> getAllConflicts(@PathVariable String timetableId) {
        return ResponseEntity.ok(ApiResponse.success(conflictService.getConflictsByTimetable(timetableId), "Conflicts retrieved", null));
    }

    @GetMapping("/{timetableId}/hard")
    @Operation(summary = "Get HARD conflicts only — must be resolved before publishing")
    public ResponseEntity<ApiResponse<List<ConflictResponse>>> getHardConflicts(@PathVariable String timetableId) {
        return ResponseEntity.ok(ApiResponse.success(conflictService.getHardConflicts(timetableId), "Hard conflicts retrieved", null));
    }

    @GetMapping("/{timetableId}/soft")
    @Operation(summary = "Get SOFT conflicts only — represent scheduling quality penalties")
    public ResponseEntity<ApiResponse<List<ConflictResponse>>> getSoftConflicts(@PathVariable String timetableId) {
        return ResponseEntity.ok(ApiResponse.success(conflictService.getSoftConflicts(timetableId), "Soft conflicts retrieved", null));
    }

    @GetMapping("/{timetableId}/hard/count")
    @Operation(summary = "Get HARD conflict count for a timetable")
    public ResponseEntity<ApiResponse<Integer>> getHardConflictCount(@PathVariable String timetableId) {
        return ResponseEntity.ok(ApiResponse.success(conflictService.getHardConflictCount(timetableId), "Hard conflict count retrieved", null));
    }

    @DeleteMapping("/{timetableId}/clear")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Clear all conflict records for a timetable")
    public ResponseEntity<ApiResponse<Void>> clearConflicts(@PathVariable String timetableId) {
        conflictService.clearConflicts(timetableId);
        return ResponseEntity.ok(ApiResponse.success(null, "All conflicts cleared", null));
    }
}
