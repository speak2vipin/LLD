package com.example.circuitbreaker;
public class CircuitBreakerOpenException extends RuntimeException {
    public CircuitBreakerOpenException() {
        super("Circuit breaker is OPEN");
    }
}