package com.cfs.BookMyShowBE.controller;

import com.cfs.BookMyShowBE.entity.Booking;
import com.cfs.BookMyShowBE.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking){
        return ResponseEntity.ok(service.createBooking(booking));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getBookingById(@PathVariable Long id){
        return service.getBookingById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings(){
        return ResponseEntity.ok(service.getAllBookings());
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUserId(
            @PathVariable Long userId
    ){
        return ResponseEntity.ok(service.getBookingsByUserId(userId));
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Booking>> getBookingsByStatus(@PathVariable String status){
        return ResponseEntity.ok(service.getBookingsByStatus(status));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Booking> updateBooking(
            @PathVariable Long id,
            @RequestBody Booking booking){
        return ResponseEntity.ok(service.updateBooking(id, booking));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBooking (@PathVariable Long id){
        service.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
