package com.smartclassroom.scheduler.modules.notification.service.impl;

import com.smartclassroom.scheduler.modules.notification.gateway.SmsGatewayClient;
import com.smartclassroom.scheduler.modules.notification.service.SmsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Service implementation for SMS dispatch delegating to SmsGatewayClient.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class SmsServiceImpl implements SmsService {

    private final SmsGatewayClient smsGatewayClient;

    @Override
    public boolean sendSms(String phoneNumber, String message) {
        log.info("Sending SMS to {}: {}", phoneNumber, message);
        return smsGatewayClient.sendSms(phoneNumber, message);
    }
}
