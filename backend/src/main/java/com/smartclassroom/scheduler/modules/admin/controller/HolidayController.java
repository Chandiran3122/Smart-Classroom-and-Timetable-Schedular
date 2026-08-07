package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayCreateRequest;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayResponse;
import com.smartclassroom.scheduler.modules.admin.dto.HolidayUpdateRequest;
import com.smartclassroom.scheduler.modules.admin.service.HolidayService;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/holidays")
@Tag(name = "Holiday Calendar Management", description = "Endpoints for managing institutional, national, and emergency holidays")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class HolidayController {

    private final HolidayService holidayService;

    public HolidayController(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    @PostMapping
    @Operation(summary = "Add a new holiday to calendar")
    public ResponseEntity<ApiResponse<HolidayResponse>> createHoliday(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @Valid @RequestBody HolidayCreateRequest request) {
        HolidayResponse response = holidayService.createHoliday(userDetails.getTenantId(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response, "Holiday created", null));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update holiday details")
    public ResponseEntity<ApiResponse<HolidayResponse>> updateHoliday(
            @PathVariable String id,
            @RequestBody HolidayUpdateRequest request) {
        HolidayResponse response = holidayService.updateHoliday(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Holiday updated", null));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get holiday by ID")
    public ResponseEntity<ApiResponse<HolidayResponse>> getHolidayById(@PathVariable String id) {
        HolidayResponse response = holidayService.getHolidayById(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Holiday retrieved", null));
    }

    @GetMapping
    @Operation(summary = "Get all holidays for institution")
    public ResponseEntity<ApiResponse<List<HolidayResponse>>> getAllHolidays(@AuthenticationPrincipal CustomUserDetails userDetails) {
        List<HolidayResponse> response = holidayService.getAllHolidays(userDetails.getTenantId());
        return ResponseEntity.ok(ApiResponse.success(response, "Holidays retrieved", null));
    }

    @GetMapping("/range")
    @Operation(summary = "Get holidays in date range")
    public ResponseEntity<ApiResponse<List<HolidayResponse>>> getHolidaysInRange(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<HolidayResponse> response = holidayService.getHolidaysInRange(userDetails.getTenantId(), startDate, endDate);
        return ResponseEntity.ok(ApiResponse.success(response, "Holidays in range retrieved", null));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete holiday from calendar")
    public ResponseEntity<ApiResponse<Void>> deleteHoliday(@PathVariable String id) {
        holidayService.deleteHoliday(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Holiday deleted", null));
    }
}
