package com.smartclassroom.scheduler.common.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartclassroom.scheduler.common.exception.ErrorCode;
import com.smartclassroom.scheduler.common.exception.ErrorResponse;
import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.common.response.ApiErrorDetail;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Standard authentication entry point for unauthorized requests.
 */
@Component
public class AuthenticationEntryPointImpl implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void commence(HttpServletRequest request,
                         HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setHeader("WWW-Authenticate", "Bearer");

        ApiResponse<ErrorResponse> payload = ApiResponse.<ErrorResponse>builder()
                .status("ERROR")
                .message("Authentication is required to access this resource")
                .data(ErrorResponse.of(ErrorCode.AUTHENTICATION_FAILED, "Authentication is required to access this resource"))
                .timestamp(java.time.Instant.now().toString())
                .requestId(request.getHeader("X-Request-ID"))
                .errors(List.of(ApiErrorDetail.builder()
                        .field("authorization")
                        .code("AUTH_REQUIRED")
                        .message("Missing or invalid bearer token")
                        .build()))
                .build();

        objectMapper.writeValue(response.getWriter(), payload);
    }
}
