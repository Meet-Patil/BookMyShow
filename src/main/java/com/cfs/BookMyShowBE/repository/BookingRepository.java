package com.cfs.BookMyShowBE.repository;

import com.cfs.BookMyShowBE.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    List<Booking> findByUserId(Long id);
    List<Booking> findByStatusIgnoreCase(String status);
}
