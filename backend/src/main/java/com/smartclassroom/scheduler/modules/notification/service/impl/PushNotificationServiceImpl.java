package com.smartclassroom.scheduler.modules.notification.service.impl;

import com.smartclassroom.scheduler.modules.notification.gateway.PushGatewayClient;
import com.smartclassroom.scheduler.modules.notification.service.PushNotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Service implementation for push notification dispatch delegating to PushGatewayClient.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class PushNotificationServiceImpl implements PushNotificationService {

    private final PushGatewayClient pushGatewayClient;

    @Override
    public boolean sendPush(String deviceToken, String title, String body, Map<String, String> data) {
        log.info("Sending push notification to token {}: title={}", deviceToken, title);
        return pushGatewayClient.sendPushNotification(deviceToken, title, body, data);
    }
}
