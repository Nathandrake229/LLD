package com.lld.ratelimiter.factory;

import com.lld.ratelimiter.enums.RateLimiterType;
import com.lld.ratelimiter.impl.TokenBucketRateLimiter;
import com.lld.ratelimiter.interfaces.IRateLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class RateLimiterFactory {
    private static Map<RateLimiterType, IRateLimiter> rateLimiterTypeIRateLimiterMap = new ConcurrentHashMap<>();

    static {
        rateLimiterTypeIRateLimiterMap.put(RateLimiterType.TOKEN_BUCKET, new TokenBucketRateLimiter());
    }

    public static IRateLimiter getRateLimiterByType(RateLimiterType type){
        return rateLimiterTypeIRateLimiterMap.get(type);
    }
}
