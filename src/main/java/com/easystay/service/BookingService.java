package com.easystay.service;

import com.easystay.dto.BookingDto;
import com.easystay.model.Booking;
import com.easystay.repository.BookingRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepo;

    public BookingService(BookingRepository bookingRepo) {
        this.bookingRepo = bookingRepo;
    }

    // ── Get All Bookings ─────────────────────────────────────────────────────
    public List<BookingDto.BookingResponse> getAll() {
        return bookingRepo.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    // ── Get User Bookings ────────────────────────────────────────────────────
    public List<BookingDto.BookingResponse> getUserBookings(String userId) {
        return bookingRepo.findByUserId(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    // ── Create Booking ───────────────────────────────────────────────────────
    public BookingDto.BookingResponse create(Booking booking) {
        Booking saved = bookingRepo.save(booking);
        return toResponse(saved);
    }

    // ── Cancel Booking ───────────────────────────────────────────────────────
    public BookingDto.BookingResponse cancel(String bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(Booking.BookingStatus.CANCELLED);
        booking.setCancelledAt(LocalDateTime.now());
        Booking saved = bookingRepo.save(booking);
        return toResponse(saved);
    }
    

    // ── Confirm Booking ──────────────────────────────────────────────────────
    public BookingDto.BookingResponse confirm(String bookingId) {
        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        booking.setStatus(Booking.BookingStatus.CONFIRMED);
        booking.setConfirmedAt(LocalDateTime.now());
        Booking saved = bookingRepo.save(booking);
        return toResponse(saved);
    }

    // ── Convert to Response ──────────────────────────────────────────────────
    private BookingDto.BookingResponse toResponse(Booking booking) {
        return new BookingDto.BookingResponse(
                booking.getId(),
                booking.getUser().getId(),
                booking.getUser().getName(),
                booking.getPgListing().getId(),
                booking.getPgListing().getName(),
                booking.getPgListing().getArea(),
                booking.getStatus().name(),
                booking.getRent(),
                booking.getCreatedAt(),
                booking.getConfirmedAt(),
                booking.getCancelledAt()
        );
    }
}
