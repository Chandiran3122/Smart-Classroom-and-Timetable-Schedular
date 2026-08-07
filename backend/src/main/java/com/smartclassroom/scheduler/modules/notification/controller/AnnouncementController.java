package com.smartclassroom.scheduler.modules.notification.controller;

import com.smartclassroom.scheduler.modules.notification.dto.AnnouncementRequest;
import com.smartclassroom.scheduler.modules.notification.dto.AnnouncementResponse;
import com.smartclassroom.scheduler.modules.notification.service.AnnouncementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for announcement broadcasting and retrieval.
 */
@RestController
@RequestMapping("/api/v1/announcements")
@RequiredArgsConstructor
public class AnnouncementController {

    private final AnnouncementService announcementService;

    /**
     * Broadcast announcement to target scope (University, Department, Program, Section, etc.).
     * POST /api/v1/announcements/broadcast?tenantId=...&publisherUserId=...
     */
    @PostMapping("/broadcast")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY')")
    public ResponseEntity<AnnouncementResponse> broadcastAnnouncement(
            @RequestParam String tenantId,
            @RequestParam String publisherUserId,
            @Valid @RequestBody AnnouncementRequest request) {
        return ResponseEntity.ok(announcementService.broadcastAnnouncement(tenantId, publisherUserId, request));
    }

    /**
     * Get paginated announcements.
     * GET /api/v1/announcements?tenantId=...&page=0&size=20
     */
    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<Page<AnnouncementResponse>> getAnnouncements(
            @RequestParam String tenantId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(announcementService.getAnnouncements(tenantId, PageRequest.of(page, size)));
    }

    /**
     * Get pinned announcements.
     * GET /api/v1/announcements/pinned?tenantId=...
     */
    @GetMapping("/pinned")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','FACULTY','STUDENT')")
    public ResponseEntity<List<AnnouncementResponse>> getPinnedAnnouncements(@RequestParam String tenantId) {
        return ResponseEntity.ok(announcementService.getPinnedAnnouncements(tenantId));
    }

    /**
     * Delete announcement.
     * DELETE /api/v1/announcements/{announcementId}?tenantId=...
     */
    @DeleteMapping("/{announcementId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN')")
    public ResponseEntity<Void> deleteAnnouncement(
            @PathVariable String announcementId,
            @RequestParam String tenantId) {
        announcementService.deleteAnnouncement(tenantId, announcementId);
        return ResponseEntity.ok().build();
    }
}
