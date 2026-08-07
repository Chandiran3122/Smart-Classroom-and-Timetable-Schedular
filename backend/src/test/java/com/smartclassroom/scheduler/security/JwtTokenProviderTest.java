package com.smartclassroom.scheduler.security;

import com.smartclassroom.scheduler.common.security.RedisTokenBlacklistService;
import com.smartclassroom.scheduler.modules.auth.security.CustomUserDetails;
import com.smartclassroom.scheduler.modules.auth.security.JwtTokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JwtTokenProviderTest {

    @InjectMocks
    private JwtTokenProvider tokenProvider;

    @Mock
    private RedisTokenBlacklistService tokenBlacklistService;

    private Authentication authentication;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(tokenProvider, "jwtSecret", "dGhpcy1pcy1hLXNlY3VyZS1kZWZhdWx0LXNlY3JldC1rZXktZm9yLXRlc3RpbmctcHVycG9zZXMtMjU2LWJpdHM=");
        ReflectionTestUtils.setField(tokenProvider, "jwtExpirationMs", 3600000L);
        ReflectionTestUtils.setField(tokenProvider, "refreshExpirationMs", 86400000L);

        CustomUserDetails userDetails = new CustomUserDetails(
                "user-123",
                "tenant-123",
                "test@university.edu",
                "hashedpassword",
                List.of(new SimpleGrantedAuthority("ROLE_FACULTY")),
                true,
                true
        );

        authentication = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }

    @Test
    @DisplayName("Should generate and validate valid Access Token")
    void shouldGenerateAndValidateAccessToken() {
        when(tokenBlacklistService.isBlacklisted(anyString())).thenReturn(false);

        String token = tokenProvider.generateAccessToken(authentication, "tenant-123");

        assertNotNull(token);
        assertTrue(tokenProvider.validateToken(token));
        assertEquals("user-123", tokenProvider.getUserIdFromToken(token));
        assertEquals("tenant-123", tokenProvider.getTenantIdFromToken(token));
    }

    @Test
    @DisplayName("Should generate valid Refresh Token")
    void shouldGenerateValidRefreshToken() {
        String refreshToken = tokenProvider.generateRefreshToken("user-123");

        assertNotNull(refreshToken);
        assertEquals("user-123", tokenProvider.getUserIdFromToken(refreshToken));
    }

    @Test
    @DisplayName("Should reject blacklisted token")
    void shouldRejectBlacklistedToken() {
        when(tokenBlacklistService.isBlacklisted(anyString())).thenReturn(true);

        String token = tokenProvider.generateAccessToken(authentication, "tenant-123");

        assertFalse(tokenProvider.validateToken(token));
    }
}
