package com.bms.service;

import java.util.List;

import com.bms.model.Booking;

public interface BookingService {

	Booking createBooking(int userId, int showId, List<String> seatIds);

	void cancelBooking(String bookingId);

}
