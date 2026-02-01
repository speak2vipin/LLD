package com.example.circuitbreaker;

import java.util.concurrent.atomic.AtomicInteger;

public class CircuitBreakerMetrics {
    final AtomicInteger failureCount = new AtomicInteger(0);
    final AtomicInteger successCount = new AtomicInteger(0);
    final AtomicInteger halfOpenCalls = new AtomicInteger(0);
    volatile long lastFailureTime = 0L;

    void reset() {
        failureCount.set(0);
        successCount.set(0);
        halfOpenCalls.set(0);
    }
}