package com.cfs.BookMyShowBE.service;

import com.cfs.BookMyShowBE.entity.BookingSeat;
import com.cfs.BookMyShowBE.repository.BookingSeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingSeatService {

    private final BookingSeatRepository bookingSeatRepository;

    public BookingSeatService(BookingSeatRepository bookingSeatRepository) {
        this.bookingSeatRepository = bookingSeatRepository;
    }

    //1.Add BookingSeat
    public BookingSeat addBookingSeat(BookingSeat bookingSeat){
        return bookingSeatRepository.save(bookingSeat);
    }
    //2.Get Booking Seat BY ID
    public Optional<BookingSeat> getBookingSeatById(Long id){
        return bookingSeatRepository.findById(id);
    }
    //3.Get all Booking seats
    public List<BookingSeat> getAllBookingSeats(){
        return bookingSeatRepository.findAll();
    }
    //4.Get Booking Seats By Booking ID
    public List<BookingSeat> getBookingSeatsByBookingId(Long bookingId){
        return bookingSeatRepository.findByBookingId(bookingId);
    }
    //5.Get Booking Seats By Seat ID
    public List<BookingSeat> getBookingSeatsBySeatId(Long seatId){
        return bookingSeatRepository.findBySeatId(seatId);
    }
    //6. Update Booking Seat
    public BookingSeat updateBookingSeat(Long id,  BookingSeat updatedBookingSeat){
        BookingSeat  existingBookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking seat not found"));

        existingBookingSeat.setBooking(updatedBookingSeat.getBooking());
        existingBookingSeat.setSeat(updatedBookingSeat.getSeat());

        return bookingSeatRepository.save(existingBookingSeat);
    }
    public void deleteBookingSeat(Long id) {
        BookingSeat bookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking seat not found"));

        bookingSeatRepository.delete(bookingSeat);
    }
}
