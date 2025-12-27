package com.lld.ratelimiter.interfaces;

import com.lld.ratelimiter.enums.RateLimiterType;

import java.util.Map;

public interface IRateLimiter {
    Boolean giveAccess(String key);
    void updateConfig(Map<String, Object> config, String key);
    RateLimiterType getRateLimiterType();
}
