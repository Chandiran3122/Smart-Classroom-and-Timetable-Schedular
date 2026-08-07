package com.smartclassroom.scheduler.modules.notification.service;

import com.smartclassroom.scheduler.modules.notification.dto.AnnouncementRequest;
import com.smartclassroom.scheduler.modules.notification.dto.AnnouncementResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Service interface for announcement broadcasting.
 */
public interface AnnouncementService {
    AnnouncementResponse broadcastAnnouncement(String tenantId, String publisherUserId, AnnouncementRequest request);
    Page<AnnouncementResponse> getAnnouncements(String tenantId, Pageable pageable);
    List<AnnouncementResponse> getPinnedAnnouncements(String tenantId);
    void deleteAnnouncement(String tenantId, String announcementId);
}
