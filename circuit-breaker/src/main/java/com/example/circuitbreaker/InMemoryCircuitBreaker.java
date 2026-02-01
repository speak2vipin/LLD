package com.example.circuitbreaker;

import java.util.function.Supplier;

class InMemoryCircuitBreaker implements CircuitBreaker {

    private volatile CircuitState state = CircuitState.CLOSED;
    private final CircuitBreakerConfig config;
    private final CircuitBreakerMetrics metrics = new CircuitBreakerMetrics();

    public InMemoryCircuitBreaker(CircuitBreakerConfig config) {
        this.config = config;
    }

    @Override
    public <T> T execute(Supplier<T> action) {
        switch (state) {
            case OPEN:
                if (isCooldownComplete()) {
                    transitionToHalfOpen();
                    return executeHalfOpen(action);
                }
                throw new CircuitBreakerOpenException();

            case HALF_OPEN:
                return executeHalfOpen(action);

            case CLOSED:
            default:
                return executeClosed(action);
        }
    }

    // ---------- State handlers ----------

    private <T> T executeClosed(Supplier<T> action) {
        try {
            T result = action.get();
            metrics.failureCount.set(0); // reset on success
            return result;
        } catch (Exception e) {
            int failures = metrics.failureCount.incrementAndGet();
            metrics.lastFailureTime = System.currentTimeMillis();

            if (failures >= config.failureThreshold) {
                transitionToOpen();
            }
            throw e;
        }
    }

    private <T> T executeHalfOpen(Supplier<T> action) {
        if (metrics.halfOpenCalls.incrementAndGet() > config.halfOpenMaxCalls) {
            transitionToOpen();
            throw new CircuitBreakerOpenException();
        }

        try {
            T result = action.get();
            int successes = metrics.successCount.incrementAndGet();

            if (successes >= config.halfOpenSuccessThreshold) {
                transitionToClosed();
            }
            return result;
        } catch (Exception e) {
            transitionToOpen();
            throw e;
        }
    }

    // ---------- State transitions ----------

    private synchronized void transitionToOpen() {
        state = CircuitState.OPEN;
        metrics.lastFailureTime = System.currentTimeMillis();
    }

    private synchronized void transitionToHalfOpen() {
        state = CircuitState.HALF_OPEN;
        metrics.reset();
    }

    private synchronized void transitionToClosed() {
        state = CircuitState.CLOSED;
        metrics.reset();
    }

    // ---------- Helpers ----------

    private boolean isCooldownComplete() {
        return System.currentTimeMillis() - metrics.lastFailureTime
                >= config.cooldownPeriodMs;
    }
}
