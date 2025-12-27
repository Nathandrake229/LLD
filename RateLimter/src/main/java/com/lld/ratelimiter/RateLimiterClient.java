package com.lld.ratelimiter;

import com.lld.ratelimiter.enums.RateLimiterType;
import com.lld.ratelimiter.factory.RateLimiterFactory;
import com.lld.ratelimiter.interfaces.IRateLimiter;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RateLimiterClient {
    private IRateLimiter rateLimiter;
    private ExecutorService executorService;

    public RateLimiterClient(RateLimiterType type) {
        rateLimiter = RateLimiterFactory.getRateLimiterByType(type);
        executorService = Executors.newFixedThreadPool(10);
    }

    public synchronized boolean processRequest(String key) {
        return rateLimiter.giveAccess(key);
    }

    public void updateConfig(Map<String, Object> config, String key){
        rateLimiter.updateConfig(config, key);
    }

}
