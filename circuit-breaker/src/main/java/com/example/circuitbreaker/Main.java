package com.example.circuitbreaker;

public class Main {
	public static void main(String[] args) {
		CircuitBreakerConfig config = new CircuitBreakerConfig(3, // failure threshold
				5000, // cooldown (ms)
				2, // successes to close
				3 // max half-open calls
		);

		CircuitBreaker cb = new InMemoryCircuitBreaker(config);

		try {
			cb.execute(() -> {
				// simulate downstream call
				throw new RuntimeException("Service failed");
			});
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}
}
