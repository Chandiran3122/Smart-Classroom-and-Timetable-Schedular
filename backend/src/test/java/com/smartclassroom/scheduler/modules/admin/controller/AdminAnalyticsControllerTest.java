package com.smartclassroom.scheduler.modules.admin.controller;

import com.smartclassroom.scheduler.modules.admin.dto.AdminDashboardStatsDto;
import com.smartclassroom.scheduler.modules.admin.service.AdminDashboardService;
import com.smartclassroom.scheduler.modules.auth.security.JwtTokenProvider;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class AdminAnalyticsControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JwtTokenProvider jwtTokenProvider;

    @MockBean
    private AdminDashboardService adminDashboardService;

    @Test
    @WithMockUser(roles = "ADMIN")
    @DisplayName("GET /api/v1/admin/dashboard-stats - Authorized Admin Access")
    public void testAdminDashboardStatsAuthorized() throws Exception {
        Mockito.when(adminDashboardService.getDashboardStats(any())).thenReturn(new AdminDashboardStatsDto());
        mockMvc.perform(get("/api/v1/admin/dashboard-stats"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "STUDENT")
    @DisplayName("GET /api/v1/admin/dashboard-stats - Unauthorized Student Access Blocked")
    public void testAdminDashboardStatsUnauthorizedForStudent() throws Exception {
        mockMvc.perform(get("/api/v1/admin/dashboard-stats"))
                .andExpect(status().isForbidden());
    }
}
