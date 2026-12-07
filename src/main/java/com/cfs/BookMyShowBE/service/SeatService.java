
package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.Seat;
import com.cfs.BookMyShowBE.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeatService {

    private final SeatRepository seatRepository;

    public SeatService(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    // 1. Add Seat
    public Seat addSeat(Seat seat) {
        return seatRepository.save(seat);
    }

    // 2. Get Seat By ID
    public Optional<Seat> getSeatById(Long id) {
        return seatRepository.findById(id);
    }

    // 3. Get All Seats
    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }

    // 4. Get Seats By Screen ID
    public List<Seat> getSeatsByScreenId(Long screenId) {
        return seatRepository.findByScreenId(screenId);
    }

    // 5. Get Seats By Type
    public List<Seat> getSeatsByType(String seatType) {
        return seatRepository.findBySeatTypeIgnoreCase(seatType);
    }

    // 6. Update Seat
    public Seat updateSeat(Long id, Seat updatedSeat) {
        Seat existingSeat = seatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        existingSeat.setSeatNumber(updatedSeat.getSeatNumber());
        existingSeat.setSeatType(updatedSeat.getSeatType());
        existingSeat.setPrice(updatedSeat.getPrice());
        existingSeat.setScreen(updatedSeat.getScreen());

        return seatRepository.save(existingSeat);
    }

    // 7. Delete Seat
    public void deleteSeat(Long id) {
        Seat seat = seatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        seatRepository.delete(seat);
    }
}
