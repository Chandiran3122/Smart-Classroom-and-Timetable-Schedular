package com.smartclassroom.scheduler.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

/**
 * Mail foundation configuration for future notification delivery.
 */
@Configuration
public class MailConfig {

    @Bean
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost(java.util.Optional.ofNullable(System.getenv("SMTP_HOST")).orElse("localhost"));
        mailSender.setPort(Integer.parseInt(java.util.Optional.ofNullable(System.getenv("SMTP_PORT")).orElse("587")));
        mailSender.setUsername(java.util.Optional.ofNullable(System.getenv("SMTP_USERNAME")).orElse(""));
        mailSender.setPassword(java.util.Optional.ofNullable(System.getenv("SMTP_PASSWORD")).orElse(""));

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", "false");
        props.put("mail.smtp.starttls.enable", "true");
        return mailSender;
    }
}
