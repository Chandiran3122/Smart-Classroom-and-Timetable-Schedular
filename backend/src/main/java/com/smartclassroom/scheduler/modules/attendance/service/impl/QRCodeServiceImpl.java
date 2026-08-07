package com.smartclassroom.scheduler.modules.attendance.service.impl;

import com.smartclassroom.scheduler.modules.attendance.dto.QRCodeResponse;
import com.smartclassroom.scheduler.modules.attendance.service.QRCodeService;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Base64;

@Service
public class QRCodeServiceImpl implements QRCodeService {

    // 16-byte key for AES-128 encryption
    private static final String AES_KEY = "SmartClassroomQR"; 

    @Override
    public QRCodeResponse generateQRCode(String tenantId, String timetableEntryId, int validitySeconds) {
        LocalDateTime expirationTime = LocalDateTime.now().plusSeconds(validitySeconds);
        long expiresEpoch = expirationTime.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();

        String rawPayload = timetableEntryId + ":" + expiresEpoch;
        String encryptedPayload = encrypt(rawPayload);

        // Standard mock Base64 representation of a PNG image representing a QR code
        String mockQrBase64Image = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mNkYAAAAAYAAjCB0C8AAAAASUVORK5CYII=";

        return QRCodeResponse.builder()
                .qrCodeBase64(mockQrBase64Image)
                .encryptedPayload(encryptedPayload)
                .expirationTime(expirationTime)
                .timetableEntryId(timetableEntryId)
                .build();
    }

    @Override
    public boolean validateQRCode(String qrPayload, String timetableEntryId) {
        if (qrPayload == null || qrPayload.isBlank()) {
            return false;
        }

        try {
            String decrypted = decrypt(qrPayload);
            if (decrypted == null) {
                return false;
            }

            String[] parts = decrypted.split(":");
            if (parts.length != 2) {
                return false;
            }

            String decryptedEntryId = parts[0];
            long expiresEpoch = Long.parseLong(parts[1]);

            // Check matching entry ID
            if (!decryptedEntryId.equals(timetableEntryId)) {
                return false;
            }

            // Check expiration time
            long nowEpoch = Instant.now().toEpochMilli();
            return nowEpoch <= expiresEpoch;

        } catch (Exception e) {
            return false;
        }
    }

    private String encrypt(String value) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(AES_KEY.getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cipher.doFinal(value.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            throw new RuntimeException("Failed to encrypt QR code payload", e);
        }
    }

    private String decrypt(String encryptedValue) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(AES_KEY.getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decrypted = cipher.doFinal(Base64.getUrlDecoder().decode(encryptedValue));
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            return null;
        }
    }
}
