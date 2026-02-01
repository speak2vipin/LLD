package com.bms.service.impl;

import com.bms.service.PaymentService;

public class PaymentServiceImpl implements PaymentService {

    @Override
    public void charge(String bookingId, double amount) {
        System.out.println("Payment successful for booking " + bookingId +
                ", Amount: ₹" + amount);
    }
}
