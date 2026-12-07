
package com.cfs.BookMyShowBE.controller;

import com.cfs.BookMyShowBE.entity.BookingSeat;
import com.cfs.BookMyShowBE.service.BookingSeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking-seats")
public class BookingSeatController {

    private final BookingSeatService service;

    public BookingSeatController(BookingSeatService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<BookingSeat> addBookingSeat(
            @RequestBody BookingSeat bookingSeat) {
        return ResponseEntity.ok(service.addBookingSeat(bookingSeat));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingSeat> getBookingSeatById(
            @PathVariable Long id) {
        return service.getBookingSeatById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<BookingSeat>> getAllBookingSeats() {
        return ResponseEntity.ok(service.getAllBookingSeats());
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<List<BookingSeat>> getBookingSeatsByBookingId(
            @PathVariable Long bookingId) {
        return ResponseEntity.ok(
                service.getBookingSeatsByBookingId(bookingId));
    }

    @GetMapping("/seat/{seatId}")
    public ResponseEntity<List<BookingSeat>> getBookingSeatsBySeatId(
            @PathVariable Long seatId) {
        return ResponseEntity.ok(
                service.getBookingSeatsBySeatId(seatId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingSeat> updateBookingSeat(
            @PathVariable Long id,
            @RequestBody BookingSeat bookingSeat) {
        return ResponseEntity.ok(
                service.updateBookingSeat(id, bookingSeat));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookingSeat(@PathVariable Long id) {
        service.deleteBookingSeat(id);
        return ResponseEntity.noContent().build();
    }
}
