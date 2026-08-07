package com.smartclassroom.scheduler.modules.notification.gateway.impl;

import com.smartclassroom.scheduler.modules.notification.gateway.PushGatewayClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Default Push Notification gateway stub implementation. Logs push dispatch.
 */
@Component
@Slf4j
public class DefaultPushGatewayClient implements PushGatewayClient {

    @Override
    public boolean sendPushNotification(String deviceToken, String title, String body, Map<String, String> data) {
        log.info("[PUSH GATEWAY] Dispatching Push Notification to token {}: {} - {}", deviceToken, title, body);
        return true;
    }
}
