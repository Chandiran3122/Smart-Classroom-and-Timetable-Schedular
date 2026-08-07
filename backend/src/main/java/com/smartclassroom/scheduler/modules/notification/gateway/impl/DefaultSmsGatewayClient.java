package com.smartclassroom.scheduler.modules.notification.gateway.impl;

import com.smartclassroom.scheduler.modules.notification.gateway.SmsGatewayClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Default SMS gateway stub implementation. Logs SMS message dispatch.
 */
@Component
@Slf4j
public class DefaultSmsGatewayClient implements SmsGatewayClient {

    @Override
    public boolean sendSms(String phoneNumber, String message) {
        log.info("[SMS GATEWAY] Dispatching SMS to {}: {}", phoneNumber, message);
        return true;
    }
}
