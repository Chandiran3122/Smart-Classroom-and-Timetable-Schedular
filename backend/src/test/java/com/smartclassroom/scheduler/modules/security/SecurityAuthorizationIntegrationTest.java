package com.smartclassroom.scheduler.modules.security;

import com.smartclassroom.scheduler.modules.auth.security.JwtTokenProvider;
import com.smartclassroom.scheduler.modules.department.service.DepartmentService;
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

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class SecurityAuthorizationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JwtTokenProvider jwtTokenProvider;

    @MockBean
    private DepartmentService departmentService;

    @Test
    @DisplayName("Unauthenticated request to protected endpoint returns 401 Unauthorized")
    public void testUnauthenticatedAccessReturns401() throws Exception {
        mockMvc.perform(get("/api/v1/departments"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    @DisplayName("Super Admin role permits masterdata access")
    public void testSuperAdminPermittedMasterdata() throws Exception {
        Mockito.when(departmentService.getAllDepartments(any())).thenReturn(List.of());
        mockMvc.perform(get("/api/v1/departments"))
                .andExpect(status().isOk());
    }
}
