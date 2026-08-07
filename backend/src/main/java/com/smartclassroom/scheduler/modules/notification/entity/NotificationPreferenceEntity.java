package com.smartclassroom.scheduler.modules.notification.entity;

import com.smartclassroom.scheduler.common.base.BaseEntity;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

/**
 * Entity for storing per-user notification delivery preferences per channel.
 */
@Entity
@Table(name = "notification_preferences",
        uniqueConstraints = @UniqueConstraint(name = "uk_pref_user_channel", columnNames = {"user_id", "channel"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class NotificationPreferenceEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, length = 36)
    private String tenantId;

    @Column(name = "user_id", nullable = false, length = 36)
    private String userId;

    @Column(name = "channel", nullable = false, length = 20)
    private String channel; // EMAIL, SMS, PUSH, IN_APP

    @Column(name = "is_enabled")
    private boolean isEnabled = true;

    @Column(name = "quiet_hours_start")
    private LocalTime quietHoursStart;

    @Column(name = "quiet_hours_end")
    private LocalTime quietHoursEnd;

    @Column(name = "language_code", length = 10)
    private String languageCode = "en";

    @Column(name = "category_preferences_json", columnDefinition = "TEXT")
    private String categoryPreferencesJson; // JSON map of category -> enabled
}
