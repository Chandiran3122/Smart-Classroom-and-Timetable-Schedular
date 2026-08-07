package com.smartclassroom.scheduler.common.security;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * Enterprise Token Revocation and Blacklist Service backed by Redis with In-Memory fallback.
 */
@Service
public class RedisTokenBlacklistService {

    private static final Logger log = LoggerFactory.getLogger(RedisTokenBlacklistService.class);
    private static final String BLACKLIST_PREFIX = "token:blacklist:";

    private final StringRedisTemplate redisTemplate;
    private final ConcurrentHashMap<String, Long> localFallbackCache = new ConcurrentHashMap<>();

    @Autowired(required = false)
    public RedisTokenBlacklistService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void blacklistToken(String jti, long expirationMs) {
        if (jti == null || expirationMs <= 0) return;
        try {
            if (redisTemplate != null) {
                redisTemplate.opsForValue().set(
                        BLACKLIST_PREFIX + jti,
                        "REVOKED",
                        expirationMs,
                        TimeUnit.MILLISECONDS
                );
            } else {
                localFallbackCache.put(jti, System.currentTimeMillis() + expirationMs);
            }
            log.info("Token JTI {} successfully blacklisted", jti);
        } catch (Exception e) {
            log.warn("Redis unavailable, using local fallback for JTI blacklisting: {}", e.getMessage());
            localFallbackCache.put(jti, System.currentTimeMillis() + expirationMs);
        }
    }

    public boolean isBlacklisted(String jti) {
        if (jti == null) return false;
        try {
            if (redisTemplate != null) {
                Boolean hasKey = redisTemplate.hasKey(BLACKLIST_PREFIX + jti);
                return Boolean.TRUE.equals(hasKey);
            }
        } catch (Exception e) {
            log.warn("Redis check failed, falling back to local cache: {}", e.getMessage());
        }

        Long expiry = localFallbackCache.get(jti);
        if (expiry != null) {
            if (System.currentTimeMillis() > expiry) {
                localFallbackCache.remove(jti);
                return false;
            }
            return true;
        }
        return false;
    }
}
