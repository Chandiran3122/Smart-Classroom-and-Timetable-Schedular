package com.smartclassroom.scheduler.modules.ai.tool;

import com.smartclassroom.scheduler.modules.notification.service.InAppNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * AI Tool for fetching unread notifications by delegating to InAppNotificationService.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ViewNotificationsTool implements AITool {

    private final InAppNotificationService inAppNotificationService;

    @Override
    public String getToolName() {
        return "viewNotifications";
    }

    @Override
    public String getDescription() {
        return "View user's unread notifications and system alerts";
    }

    @Override
    public Object execute(String tenantId, String userId, Map<String, Object> params) {
        log.info("Tool viewNotifications executing for userId={}", userId);
        return inAppNotificationService.getUnreadNotifications(userId);
    }
}
