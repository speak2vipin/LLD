package com.bms.service;

public interface PaymentService {
    void charge(String bookingId, double amount);
}