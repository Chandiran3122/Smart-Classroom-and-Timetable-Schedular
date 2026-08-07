package com.smartclassroom.scheduler.modules.notification.gateway;

/**
 * Gateway client interface for dispatching SMS notifications.
 * Can be implemented via Twilio, AWS SNS, or custom SMS gateway.
 */
public interface SmsGatewayClient {
    boolean sendSms(String phoneNumber, String message);
}
