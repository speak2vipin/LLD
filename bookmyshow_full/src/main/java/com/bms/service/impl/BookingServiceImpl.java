package com.bms.service.impl;

import com.bms.db.InMemoryDatabase;
import com.bms.model.*;
import com.bms.service.BookingService;
import com.bms.service.PaymentService;
import com.bms.service.RefundService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class BookingServiceImpl implements BookingService {

    private final PaymentService paymentService = new PaymentServiceImpl();
    private final RefundService refundService = new RefundServiceImpl();

    @Override
    public Booking createBooking(int userId, int showId, List<String> seatIds) {
        User user = InMemoryDatabase.users.get(userId);
        Show show = InMemoryDatabase.shows.get(showId);

        if (user == null || show == null)
            throw new RuntimeException("Invalid user or show");
        
        List<Seat> seats = new ArrayList<>();
        synchronized (show.getLock()) {
            // Lock seats
            for (String seatId : seatIds) {
                Seat seat = show.getSeatMap().get(seatId);
                seats.add(seat);
                if (seat==null || (seat.getSeatStatus()==SeatStatus.BOOKED))
                    throw new RuntimeException("Seat unavailable: " + seatId);
            }

            Booking booking = new Booking();
            booking.setId(UUID.randomUUID().toString());
            booking.setUser(user);
            booking.setShow(show);
            booking.setSeats(seats);
            booking.setAmount(seatIds.size() * show.getPricePerSeat());

            // Charge payment
            paymentService.charge(booking.getId(), booking.getAmount());

            InMemoryDatabase.bookings.put(booking.getId(), booking);
            return booking;
        }
    }

    @Override
    public void cancelBooking(String bookingId) {
        Booking booking = InMemoryDatabase.bookings.remove(bookingId);
        if (booking == null) return;

        synchronized (booking.getShow().getLock()) {
            // Release seats
            for (Seat seat : booking.getSeats()) {
                Seat seat = booking.getShow().getSeatMap().get(seatId);
                if (seat != null) 
                	seat.setSeatStatus(SeatStatus.AVAILABLE);
            }
        }

        // Refund
        refundService.refund(bookingId, booking.getAmount());
    }
}
