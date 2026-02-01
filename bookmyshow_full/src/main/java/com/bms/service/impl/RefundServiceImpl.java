package com.bms.service.impl;


import java.util.concurrent.ConcurrentHashMap;
import com.bms.service.RefundService;

public class RefundServiceImpl implements RefundService {

    // Track refunded bookings to avoid double refunds
    private static final ConcurrentHashMap<String, Boolean> refunded =
            new ConcurrentHashMap<>();

    @Override
    public void refund(String bookingId, double amount) {
        // Idempotency check
        if (refunded.putIfAbsent(bookingId, true) != null) {
            return; // already refunded
        }

        // Simulate refund processing
        System.out.println("Refund initiated for booking " + bookingId +
                ", Amount: ₹" + amount);
    }
}