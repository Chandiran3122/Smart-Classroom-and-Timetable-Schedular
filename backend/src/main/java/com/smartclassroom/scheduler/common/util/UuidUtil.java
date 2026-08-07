package com.smartclassroom.scheduler.common.util;

import java.util.UUID;

public final class UuidUtil {
    private UuidUtil() {}

    public static String generateUuid() {
        return UUID.randomUUID().toString();
    }

    public static boolean isValidUuid(String uuidStr) {
        if (uuidStr == null) return false;
        try {
            UUID.fromString(uuidStr);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
