package com.smartclassroom.scheduler.modules.auth.dto;

public class OtpResponse {
    private boolean verified;
    private String message;
    private String referenceToken;

    public OtpResponse() {
    }

    public OtpResponse(boolean verified, String message, String referenceToken) {
        this.verified = verified;
        this.message = message;
        this.referenceToken = referenceToken;
    }

    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getReferenceToken() { return referenceToken; }
    public void setReferenceToken(String referenceToken) { this.referenceToken = referenceToken; }
}
