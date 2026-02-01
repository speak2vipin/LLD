package com.example.circuitbreaker;

public class CircuitBreakerConfig {
	final int failureThreshold;
	final long cooldownPeriodMs;
	final int halfOpenSuccessThreshold;
	final int halfOpenMaxCalls;

	public CircuitBreakerConfig(int failureThreshold, long cooldownPeriodMs, int halfOpenSuccessThreshold,
			int halfOpenMaxCalls) {
		this.failureThreshold = failureThreshold;
		this.cooldownPeriodMs = cooldownPeriodMs;
		this.halfOpenSuccessThreshold = halfOpenSuccessThreshold;
		this.halfOpenMaxCalls = halfOpenMaxCalls;
	}
}
