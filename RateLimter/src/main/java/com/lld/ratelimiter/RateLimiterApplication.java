package com.lld.ratelimiter;

import com.lld.ratelimiter.enums.RateLimiterType;
import com.lld.ratelimiter.factory.RateLimiterFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@SpringBootApplication
public class RateLimiterApplication {

	public static void main(String[] args) {
		SpringApplication.run(RateLimiterApplication.class, args);
        RateLimiterClient rateLimiterClient = new RateLimiterClient(RateLimiterType.TOKEN_BUCKET);
        sendBurst("user1", rateLimiterClient);
	}

    private static void sendBurst(String key, RateLimiterClient rateLimiterClient){
        List<CompletableFuture<Boolean>> futureList = new ArrayList<>();
        for(int i=0;i<100;i++){
            futureList.add(rateLimiterClient.processRequest(key));
        }

        //wait until all the requests in the burst are complete
        futureList.stream().forEach(e-> {
            try {
                e.get();
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            } catch (ExecutionException ex) {
                throw new RuntimeException(ex);
            }
        });

        //count how many passed and failed

        long allowed = futureList.stream().filter(CompletableFuture::join).count();

        System.out.printf("Results: %d allowed, %d blocked (total: %d)%n", allowed,
                100 - allowed, 100);
    }

}
