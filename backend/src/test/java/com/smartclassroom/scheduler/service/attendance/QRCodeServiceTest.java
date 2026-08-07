package com.smartclassroom.scheduler.service.attendance;

import com.smartclassroom.scheduler.modules.attendance.dto.QRCodeResponse;
import com.smartclassroom.scheduler.modules.attendance.service.QRCodeService;
import com.smartclassroom.scheduler.modules.attendance.service.impl.QRCodeServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QRCodeServiceTest {

    private QRCodeService qrCodeService;

    @BeforeEach
    void setUp() {
        qrCodeService = new QRCodeServiceImpl();
    }

    @Test
    @DisplayName("Should generate dynamic encrypted QR payload and validate successfully within window")
    void generateAndValidate_Success() {
        String timetableEntryId = "entry-123";
        QRCodeResponse response = qrCodeService.generateQRCode("tenant-1", timetableEntryId, 60);

        assertNotNull(response);
        assertNotNull(response.getEncryptedPayload());
        assertEquals(timetableEntryId, response.getTimetableEntryId());

        boolean isValid = qrCodeService.validateQRCode(response.getEncryptedPayload(), timetableEntryId);
        assertTrue(isValid);
    }

    @Test
    @DisplayName("Should fail validation for expired QR code payload")
    void validate_Expired_Failure() throws InterruptedException {
        String timetableEntryId = "entry-123";
        // Generate with 1 second validity
        QRCodeResponse response = qrCodeService.generateQRCode("tenant-1", timetableEntryId, 1);

        // Wait 1.5 seconds to expire
        Thread.sleep(1500);

        boolean isValid = qrCodeService.validateQRCode(response.getEncryptedPayload(), timetableEntryId);
        assertFalse(isValid);
    }

    @Test
    @DisplayName("Should fail validation for mismatched timetable entry ID")
    void validate_MismatchedEntry_Failure() {
        String timetableEntryId = "entry-123";
        QRCodeResponse response = qrCodeService.generateQRCode("tenant-1", timetableEntryId, 60);

        boolean isValid = qrCodeService.validateQRCode(response.getEncryptedPayload(), "entry-456");
        assertFalse(isValid);
    }
}
