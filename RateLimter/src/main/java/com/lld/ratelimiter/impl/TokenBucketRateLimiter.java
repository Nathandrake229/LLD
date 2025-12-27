package com.lld.ratelimiter.impl;

import com.lld.ratelimiter.beans.Bucket;
import com.lld.ratelimiter.enums.RateLimiterType;
import com.lld.ratelimiter.interfaces.IRateLimiter;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.*;


public class TokenBucketRateLimiter implements IRateLimiter {

    private RateLimiterType rateLimiterType;
    private Map<String, Bucket> buckets = new ConcurrentHashMap<>();
    private ScheduledExecutorService scheduler;

    public TokenBucketRateLimiter() {
        rateLimiterType = RateLimiterType.TOKEN_BUCKET;
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        startRefillProcess();
    }

    private void startRefillProcess() {
        scheduler.scheduleAtFixedRate(()->{
            for(Bucket bucket: buckets.values()){
                bucket.refill();
            }
        }, 0, 1, TimeUnit.SECONDS);
    }

    @Override
    public Boolean giveAccess(String key) {
        if(buckets.containsKey(key)){
            return buckets.get(key).consume();
        }
        else{
            Bucket bucket = new Bucket();
            buckets.put(key, bucket);
            return buckets.get(key).consume();
        }
    }

    @Override
    public void updateConfig(Map<String, Object> config, String key) {
        if(buckets.containsKey(key)){
            buckets.get(key).setBucketCapacity((Integer) config.get("bucketCapacity"));
            buckets.get(key).setRefreshRate((Integer) config.get("refreshRate"));
        }
    }

    @Override
    public RateLimiterType getRateLimiterType() {
        return rateLimiterType;
    }
}
