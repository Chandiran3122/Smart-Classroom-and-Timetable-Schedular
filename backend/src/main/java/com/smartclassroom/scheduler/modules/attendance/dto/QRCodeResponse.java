package com.smartclassroom.scheduler.modules.attendance.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QRCodeResponse {

    private String qrCodeBase64;
    private String encryptedPayload;
    private LocalDateTime expirationTime;
    private String timetableEntryId;
}
