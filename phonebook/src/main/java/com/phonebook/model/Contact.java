package com.phonebook.model;

import java.util.concurrent.atomic.AtomicInteger;

public class Contact {
	public final String name;
	public final String phoneNumber;
	public final AtomicInteger callCount = new AtomicInteger(0);

	public Contact(String name, String phoneNumber) {
		this.name = name;
		this.phoneNumber = phoneNumber;
	}

	public void incrementCallCount() {
		callCount.incrementAndGet();
	}
}