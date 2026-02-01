package com.phonebook.model.practice;

import java.util.concurrent.atomic.AtomicLong;

public class Contact {
	
	String name;
	String phoneNumber;
	AtomicLong callCount;
	
	public Contact(String name, String phoneNumber) {
		this.name = name;
		this.phoneNumber = phoneNumber;
	}
	

}