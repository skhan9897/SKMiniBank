package com.skpublicservicebankofindia.security;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class RateLimiter {
    private static final Map<String, RequestCounter> requestCounts = new ConcurrentHashMap<>();
    private static final int MAX_REQUESTS_PER_MINUTE = 60;

    public static boolean isAllowed(String ipAddress) {
        long now = System.currentTimeMillis();
        RequestCounter counter = requestCounts.compute(ipAddress, (ip, count) -> {
            if (count == null || (now - count.startTime) > 60000) {
                return new RequestCounter(now, 1);
            } else {
                count.count++;
                return count;
            }
        });
        return counter.count <= MAX_REQUESTS_PER_MINUTE;
    }

    private static class RequestCounter {
        long startTime;
        int count;

        RequestCounter(long startTime, int count) {
            this.startTime = startTime;
            this.count = count;
        }
    }
}
