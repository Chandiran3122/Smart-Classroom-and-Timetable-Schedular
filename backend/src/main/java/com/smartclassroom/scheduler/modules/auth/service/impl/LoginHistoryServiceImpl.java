package com.smartclassroom.scheduler.modules.auth.service.impl;

import com.smartclassroom.scheduler.modules.auth.entity.LoginHistoryEntity;
import com.smartclassroom.scheduler.modules.auth.repository.LoginHistoryRepository;
import com.smartclassroom.scheduler.modules.auth.service.LoginHistoryService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class LoginHistoryServiceImpl implements LoginHistoryService {

    private static final Logger log = LoggerFactory.getLogger(LoginHistoryServiceImpl.class);
    private final LoginHistoryRepository loginHistoryRepository;

    public LoginHistoryServiceImpl(LoginHistoryRepository loginHistoryRepository) {
        this.loginHistoryRepository = loginHistoryRepository;
    }

    private String extractClientIp(HttpServletRequest request) {
        if (request == null) return "UNKNOWN";
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }

    private String extractBrowser(String userAgent) {
        if (userAgent == null) return "UNKNOWN";
        if (userAgent.contains("Chrome")) return "Chrome";
        if (userAgent.contains("Firefox")) return "Firefox";
        if (userAgent.contains("Safari") && !userAgent.contains("Chrome")) return "Safari";
        if (userAgent.contains("Edg")) return "Edge";
        return "Other";
    }

    private String extractOs(String userAgent) {
        if (userAgent == null) return "UNKNOWN";
        if (userAgent.contains("Windows")) return "Windows";
        if (userAgent.contains("Mac")) return "macOS";
        if (userAgent.contains("Linux")) return "Linux";
        if (userAgent.contains("Android")) return "Android";
        if (userAgent.contains("iPhone") || userAgent.contains("iPad")) return "iOS";
        return "Other";
    }

    private String extractDevice(String userAgent) {
        if (userAgent == null) return "Desktop";
        if (userAgent.contains("Mobile") || userAgent.contains("Android") || userAgent.contains("iPhone")) {
            return "Mobile";
        }
        if (userAgent.contains("iPad") || userAgent.contains("Tablet")) {
            return "Tablet";
        }
        return "Desktop";
    }

    @Override
    @Transactional
    public void recordLoginSuccess(String userId, String tenantId, HttpServletRequest request) {
        String userAgent = request != null ? request.getHeader("User-Agent") : null;
        LoginHistoryEntity history = LoginHistoryEntity.builder()
                .userId(userId)
                .tenantId(tenantId)
                .loginTime(LocalDateTime.now())
                .ipAddress(extractClientIp(request))
                .browser(extractBrowser(userAgent))
                .operatingSystem(extractOs(userAgent))
                .device(extractDevice(userAgent))
                .status("SUCCESS")
                .build();

        loginHistoryRepository.save(history);
        log.info("Recorded successful login for user {} from IP {}", userId, history.getIpAddress());
    }

    @Override
    @Transactional
    public void recordLoginFailure(String userId, String tenantId, String status, String failureReason, HttpServletRequest request) {
        String userAgent = request != null ? request.getHeader("User-Agent") : null;
        LoginHistoryEntity history = LoginHistoryEntity.builder()
                .userId(userId)
                .tenantId(tenantId)
                .loginTime(LocalDateTime.now())
                .ipAddress(extractClientIp(request))
                .browser(extractBrowser(userAgent))
                .operatingSystem(extractOs(userAgent))
                .device(extractDevice(userAgent))
                .status(status)
                .failureReason(failureReason)
                .build();

        loginHistoryRepository.save(history);
        log.warn("Recorded failed login [{}] for user {} from IP: {}", status, userId, history.getIpAddress());
    }

    @Override
    @Transactional
    public void recordLogout(String userId) {
        loginHistoryRepository.findByUserIdOrderByLoginTimeDesc(userId).stream().findFirst().ifPresent(history -> {
            history.setLogoutTime(LocalDateTime.now());
            loginHistoryRepository.save(history);
        });
    }
}
