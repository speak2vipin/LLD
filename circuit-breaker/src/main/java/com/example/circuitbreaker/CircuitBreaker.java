package com.example.circuitbreaker;
import java.util.function.Supplier;

interface CircuitBreaker {
    <T> T execute(Supplier<T> action);
}
