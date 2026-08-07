package com.smartclassroom.scheduler.modules.auth.dto;

public class RefreshTokenResponse {
    private String token;
    private String refreshToken;
    private String tokenType = "Bearer";

    public RefreshTokenResponse() {
    }

    public RefreshTokenResponse(String token, String refreshToken, String tokenType) {
        this.token = token;
        this.refreshToken = refreshToken;
        this.tokenType = tokenType != null ? tokenType : "Bearer";
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getRefreshToken() { return refreshToken; }
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; }

    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }
}
