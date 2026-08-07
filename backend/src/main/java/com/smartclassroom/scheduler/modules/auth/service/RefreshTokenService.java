package com.smartclassroom.scheduler.modules.auth.service;

import com.smartclassroom.scheduler.modules.auth.entity.RefreshTokenEntity;

public interface RefreshTokenService {
    RefreshTokenEntity createRefreshToken(String userId, String rawToken, String ipAddress, String userAgent);
    RefreshTokenEntity verifyRefreshToken(String rawToken);
    void revokeRefreshToken(String rawToken);
    void revokeAllUserTokens(String userId);
}
