
package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.Booking;
import com.cfs.BookMyShowBE.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // 1. Create Booking
    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }

    // 2. Get Booking By ID
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    // 3. Get All Bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // 4. Get Bookings By User ID
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    // 5. Get Bookings By Status
    public List<Booking> getBookingsByStatus(String status) {
        return bookingRepository.findByStatusIgnoreCase(status);
    }

    // 6. Update Booking
    public Booking updateBooking(Long id, Booking updatedBooking) {
        Booking existingBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        existingBooking.setUser(updatedBooking.getUser());
        existingBooking.setShow(updatedBooking.getShow());
        existingBooking.setTotalSeats(updatedBooking.getTotalSeats());
        existingBooking.setTotalAmount(updatedBooking.getTotalAmount());
        existingBooking.setStatus(updatedBooking.getStatus());

        return bookingRepository.save(existingBooking);
    }

    // 7. Delete Booking
    public void deleteBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        bookingRepository.delete(booking);
    }
}
