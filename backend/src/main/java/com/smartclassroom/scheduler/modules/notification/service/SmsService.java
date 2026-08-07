package com.smartclassroom.scheduler.modules.notification.service;

/**
 * Service interface for SMS dispatch.
 */
public interface SmsService {
    boolean sendSms(String phoneNumber, String message);
}
