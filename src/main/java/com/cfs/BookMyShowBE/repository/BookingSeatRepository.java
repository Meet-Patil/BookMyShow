package com.cfs.BookMyShowBE.repository;

import com.cfs.BookMyShowBE.entity.BookingSeat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingSeatRepository  extends JpaRepository<BookingSeat,Long> {
    List<BookingSeat> findByBookingId(Long bookingId);
    List<BookingSeat> findBySeatId(Long seatId);
}
