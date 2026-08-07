package com.smartclassroom.scheduler.modules.notification.service.impl;

import com.smartclassroom.scheduler.modules.notification.dto.AnnouncementRequest;
import com.smartclassroom.scheduler.modules.notification.dto.AnnouncementResponse;
import com.smartclassroom.scheduler.modules.notification.entity.AnnouncementEntity;
import com.smartclassroom.scheduler.modules.notification.event.NotificationEvents.AnnouncementBroadcastEvent;
import com.smartclassroom.scheduler.modules.notification.repository.AnnouncementRepository;
import com.smartclassroom.scheduler.modules.notification.service.AnnouncementService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Service implementation for announcement broadcasting and management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AnnouncementServiceImpl implements AnnouncementService {

    private final AnnouncementRepository announcementRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public AnnouncementResponse broadcastAnnouncement(String tenantId, String publisherUserId, AnnouncementRequest request) {
        log.info("Broadcasting announcement title='{}' targetScope={}", request.getTitle(), request.getTargetScope());
        String id = UUID.randomUUID().toString();
        AnnouncementEntity entity = AnnouncementEntity.builder()
                .id(id)
                .tenantId(tenantId)
                .title(request.getTitle())
                .body(request.getBody())
                .targetScope(request.getTargetScope())
                .scopeId(request.getScopeId())
                .priority(request.getPriority() != null ? request.getPriority() : "NORMAL")
                .isPinned(request.isPinned())
                .publishedBy(publisherUserId)
                .publishedAt(LocalDateTime.now())
                .expiresAt(request.getExpiresAt())
                .build();

        AnnouncementEntity saved = announcementRepository.save(entity);
        eventPublisher.publishEvent(new AnnouncementBroadcastEvent(this, tenantId, saved.getId(), saved.getTargetScope()));
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AnnouncementResponse> getAnnouncements(String tenantId, Pageable pageable) {
        return announcementRepository.findByTenantIdAndIsDeletedFalseOrderByIsPinnedDescCreatedAtDesc(tenantId, pageable)
                .map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AnnouncementResponse> getPinnedAnnouncements(String tenantId) {
        return announcementRepository.findByTenantIdAndIsPinnedTrueAndIsDeletedFalse(tenantId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteAnnouncement(String tenantId, String announcementId) {
        announcementRepository.findById(announcementId)
                .filter(a -> a.getTenantId().equals(tenantId))
                .ifPresent(a -> {
                    a.setIsDeleted(true);
                    announcementRepository.save(a);
                });
    }

    private AnnouncementResponse toResponse(AnnouncementEntity entity) {
        return AnnouncementResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .body(entity.getBody())
                .targetScope(entity.getTargetScope())
                .scopeId(entity.getScopeId())
                .priority(entity.getPriority())
                .isPinned(entity.isPinned())
                .publishedBy(entity.getPublishedBy())
                .publishedAt(entity.getPublishedAt())
                .expiresAt(entity.getExpiresAt())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
