package com.smartclassroom.scheduler.modules.notification.service;

/**
 * Service interface for email dispatch.
 */
public interface EmailService {
    boolean sendEmail(String toEmail, String subject, String bodyHtml);
}
