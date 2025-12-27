package com.lld.ratelimiter.beans;

import lombok.Data;

import java.util.concurrent.locks.ReentrantLock;

@Data
public class Bucket {
    private Integer bucketCapacity = 5;
    private Integer refreshRate = 2;
    private Integer tokenCount;
    private final ReentrantLock reentrantLock;

    public Bucket() {
        this.tokenCount = bucketCapacity;
        this.reentrantLock = new ReentrantLock();
    }

    public Integer getBucketCapacity() {
        return bucketCapacity;
    }

    public void setBucketCapacity(Integer bucketCapacity) {
        this.bucketCapacity = bucketCapacity;
    }

    public Integer getRefreshRate() {
        return refreshRate;
    }

    public void setRefreshRate(Integer refreshRate) {
        this.refreshRate = refreshRate;
    }

    public void refill(){
        reentrantLock.lock();
        try{
            tokenCount = Math.min(bucketCapacity, tokenCount+refreshRate);
            System.out.println("tokenCount : " + tokenCount);
        }
        finally {
            reentrantLock.unlock();
        }
    }

    public boolean consume(){
        reentrantLock.lock();
        try{
            if(tokenCount>0){
                tokenCount--;
                System.out.println("true");
                return true;
            }
        }
        finally {
            reentrantLock.unlock();
        }
        System.out.println("false");
        return false;
    }
}
