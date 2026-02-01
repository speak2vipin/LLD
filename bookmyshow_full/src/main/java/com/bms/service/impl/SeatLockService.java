package com.bms.service.impl;

import java.util.List;

import com.bms.model.SeatStatus;
import com.bms.model.Show;

public class SeatLockService {

    public synchronized boolean lockSeats(Show show, List<Integer> seatIds) {
        
        for (int seatId : seatIds) {
            if (show.getSeatStatusMap().get(seatId) != SeatStatus.AVAILABLE) {
                return false;
            }
        }

        // lock seats
        for (int seatId : seatIds) {
            show.getSeatStatusMap().put(seatId, SeatStatus.LOCKED);
        }
        return true;
    }

    public void releaseSeats(Show show, List<Integer> seatIds) {
        for (int seatId : seatIds) {
            show.getSeatStatusMap().put(seatId, SeatStatus.AVAILABLE);
        }
    }
}
