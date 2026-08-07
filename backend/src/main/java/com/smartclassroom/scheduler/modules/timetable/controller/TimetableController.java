package com.smartclassroom.scheduler.modules.timetable.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.timetable.dto.*;
import com.smartclassroom.scheduler.modules.timetable.model.*;
import com.smartclassroom.scheduler.modules.timetable.service.TimetableService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/timetables")
@Tag(name = "Timetable Engine", description = "Enterprise timetable scheduling, versioning, publish/archive/rollback, and schedule view endpoints")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD', 'FACULTY')")
public class TimetableController {

    private final TimetableService timetableService;

    public TimetableController(TimetableService timetableService) {
        this.timetableService = timetableService;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Create a new timetable draft for a section/semester")
    public ResponseEntity<ApiResponse<TimetableResponse>> createTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody TimetableCreateRequest request) {
        TimetableResponse response = timetableService.createTimetable(userDetails.getTenantId(), userDetails.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Timetable draft created successfully", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get timetable by ID")
    public ResponseEntity<ApiResponse<TimetableResponse>> getTimetableById(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.getTimetableById(id), "Timetable retrieved", null));
    }

    @GetMapping("/semester/{semesterId}")
    @Operation(summary = "Get all timetables for a semester")
    public ResponseEntity<ApiResponse<List<TimetableResponse>>> getBySemester(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String semesterId) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.getTimetablesBySemester(userDetails.getTenantId(), semesterId), "Timetables retrieved", null));
    }

    @GetMapping("/section/{sectionId}")
    @Operation(summary = "Get all timetables for a section")
    public ResponseEntity<ApiResponse<List<TimetableResponse>>> getBySection(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String sectionId) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.getTimetablesBySection(userDetails.getTenantId(), sectionId), "Timetables retrieved", null));
    }

    @PostMapping("/search")
    @Operation(summary = "Advanced timetable search by semester, department, section, status")
    public ResponseEntity<ApiResponse<List<TimetableResponse>>> searchTimetables(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody TimetableSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.searchTimetables(userDetails.getTenantId(), request), "Search results retrieved", null));
    }

    @PostMapping("/{id}/publish")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Publish a DRAFT timetable — makes it visible to faculty and students")
    public ResponseEntity<ApiResponse<TimetableResponse>> publishTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.publishTimetable(id, userDetails.getId()), "Timetable published successfully", null));
    }

    @PostMapping("/{id}/archive")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Archive a published timetable — moves to historical records")
    public ResponseEntity<ApiResponse<TimetableResponse>> archiveTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.archiveTimetable(id, userDetails.getId()), "Timetable archived successfully", null));
    }

    @PostMapping("/{id}/rollback")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'HOD')")
    @Operation(summary = "Rollback a published timetable to DRAFT status")
    public ResponseEntity<ApiResponse<TimetableResponse>> rollbackTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.rollbackTimetable(id, userDetails.getId()), "Timetable rolled back to draft", null));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Soft-delete a timetable")
    public ResponseEntity<ApiResponse<Void>> deleteTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        timetableService.softDeleteTimetable(id, userDetails.getId());
        return ResponseEntity.ok(ApiResponse.success(null, "Timetable deleted successfully", null));
    }

    @PostMapping("/{id}/lock")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Lock a timetable to prevent further modifications")
    public ResponseEntity<ApiResponse<TimetableResponse>> lockTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.lockTimetable(id, userDetails.getId()), "Timetable locked", null));
    }

    @PostMapping("/{id}/unlock")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    @Operation(summary = "Unlock a locked timetable")
    public ResponseEntity<ApiResponse<TimetableResponse>> unlockTimetable(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.unlockTimetable(id, userDetails.getId()), "Timetable unlocked", null));
    }

    @GetMapping("/{id}/entries")
    @Operation(summary = "Get all timetable entries for a timetable ID")
    public ResponseEntity<ApiResponse<List<TimetableEntryResponse>>> getTimetableEntries(@PathVariable String id) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.getTimetableEntries(id), "Timetable entries retrieved", null));
    }

    @GetMapping("/{timetableId}/faculty/{facultyId}/schedule")
    @Operation(summary = "Get faculty weekly schedule from timetable")
    public ResponseEntity<ApiResponse<FacultyScheduleModel>> getFacultySchedule(
            @PathVariable String timetableId,
            @PathVariable String facultyId) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.getFacultySchedule(timetableId, facultyId), "Faculty schedule retrieved", null));
    }

    @GetMapping("/{timetableId}/section/{sectionId}/schedule")
    @Operation(summary = "Get section weekly schedule from timetable")
    public ResponseEntity<ApiResponse<SectionScheduleModel>> getSectionSchedule(
            @PathVariable String timetableId,
            @PathVariable String sectionId) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.getSectionSchedule(timetableId, sectionId), "Section schedule retrieved", null));
    }

    @GetMapping("/{timetableId}/room/{roomId}/schedule")
    @Operation(summary = "Get room occupancy schedule from timetable")
    public ResponseEntity<ApiResponse<RoomScheduleModel>> getRoomSchedule(
            @PathVariable String timetableId,
            @PathVariable String roomId) {
        return ResponseEntity.ok(ApiResponse.success(timetableService.getRoomSchedule(timetableId, roomId), "Room schedule retrieved", null));
    }
}
