package com.smartclassroom.scheduler.common.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartclassroom.scheduler.common.exception.ErrorCode;
import com.smartclassroom.scheduler.common.exception.ErrorResponse;
import com.smartclassroom.scheduler.common.response.ApiResponse;
import com.smartclassroom.scheduler.common.response.ApiErrorDetail;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * Standard access denied handler for authorization failures.
 */
@Component
public class AccessDeniedHandlerImpl implements AccessDeniedHandler {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handle(HttpServletRequest request,
                       HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        ApiResponse<ErrorResponse> payload = ApiResponse.<ErrorResponse>builder()
                .status("ERROR")
                .message("You do not have sufficient privileges to perform this action")
                .data(ErrorResponse.of(ErrorCode.ACCESS_DENIED, "You do not have sufficient privileges to perform this action"))
                .timestamp(java.time.Instant.now().toString())
                .requestId(request.getHeader("X-Request-ID"))
                .errors(List.of(ApiErrorDetail.builder()
                        .field("authorization")
                        .code("FORBIDDEN")
                        .message("The current principal is not authorized for this operation")
                        .build()))
                .build();

        objectMapper.writeValue(response.getWriter(), payload);
    }
}
