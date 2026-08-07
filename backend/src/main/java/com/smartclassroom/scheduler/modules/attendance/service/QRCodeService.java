package com.smartclassroom.scheduler.modules.attendance.service;

import com.smartclassroom.scheduler.modules.attendance.dto.QRCodeResponse;

public interface QRCodeService {

    QRCodeResponse generateQRCode(String tenantId, String timetableEntryId, int validitySeconds);

    boolean validateQRCode(String qrPayload, String timetableEntryId);
}
