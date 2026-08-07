package com.smartclassroom.scheduler.modules.auth.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartclassroom.scheduler.modules.auth.dto.LoginRequest;
import com.smartclassroom.scheduler.modules.auth.dto.LoginResponse;
import com.smartclassroom.scheduler.modules.auth.service.AuthService;
import com.smartclassroom.scheduler.modules.auth.security.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuthService authService;

    @MockBean
    private JwtTokenProvider jwtTokenProvider;

    @Test
    @DisplayName("POST /api/v1/auth/login - Success returning JWT Token")
    public void testLoginSuccess() throws Exception {
        LoginRequest request = new LoginRequest();
        request.setTenantCode("MAIN");
        request.setEmail("admin@university.edu");
        request.setPassword("AdminPass123!");

        LoginResponse response = LoginResponse.builder()
                .token("mocked.jwt.token.secret")
                .refreshToken("mocked.refresh.token")
                .tokenType("Bearer")
                .userId("usr-101")
                .email("admin@university.edu")
                .roles(List.of("ROLE_ADMIN"))
                .build();

        given(authService.login(any(LoginRequest.class), any(HttpServletRequest.class))).willReturn(response);

        mockMvc.perform(post("/api/v1/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.token").value("mocked.jwt.token.secret"))
                .andExpect(jsonPath("$.data.email").value("admin@university.edu"));
    }
}
