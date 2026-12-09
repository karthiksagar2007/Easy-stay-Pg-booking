package com.easystay.controller;

import com.easystay.dto.BookingDto;
import com.easystay.model.Booking;
import com.easystay.model.PgListing;
import com.easystay.model.User;
import com.easystay.repository.BookingRepository;
import com.easystay.repository.PgListingRepository;
import com.easystay.repository.UserRepository;
import com.easystay.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingService bookingService;
    private final BookingRepository bookingRepo;
    private final UserRepository userRepo;
    private final PgListingRepository pgRepo;

    public BookingController(BookingService bookingService, BookingRepository bookingRepo,
                            UserRepository userRepo, PgListingRepository pgRepo) {
        this.bookingService = bookingService;
        this.bookingRepo = bookingRepo;
        this.userRepo = userRepo;
        this.pgRepo = pgRepo;
    }

    // ── GET /api/bookings — get user's bookings ───────────────────────────────
    @GetMapping
    public ResponseEntity<List<BookingDto.BookingResponse>> getMyBookings(Authentication auth) {
        if (auth == null || auth.getPrincipal() == null) {
            return ResponseEntity.ok(List.of());
        }
        String userId = auth.getPrincipal().toString();
        return ResponseEntity.ok(bookingService.getUserBookings(userId));
    }

    // ── POST /api/bookings — create new booking ───────────────────────────────
    @PostMapping
    public ResponseEntity<?> createBooking(
            @RequestBody BookingDto.BookingRequest req,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        try {
            // Try to get userId from auth header or from request email
            String userId = null;
            
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7);
                // Validate token and extract userId here if needed
                // For now using email from request
            }
            
            // Find user by email from request
            User user = userRepo.findByEmail(req.userEmail())
                    .orElseGet(() -> {
                        // If user doesn't exist, create a temporary guest booking
                        User guest = new User();
                        guest.setName(req.userName());
                        guest.setEmail(req.userEmail());
                        guest.setPassword(""); // No password for guest
                        guest.setRole(User.Role.USER);
                        return userRepo.save(guest);
                    });
            
            // Find a PG in the specified city
            PgListing pg = null;
            if (req.pgListingId() != null && !req.pgListingId().isEmpty()) {
                pg = pgRepo.findById(req.pgListingId())
                        .orElse(null);
            }
            
            if (pg == null && req.city() != null && !req.city().isEmpty()) {
                // Find first available PG in the city
                pg = pgRepo.findAll().stream()
                        .filter(p -> p.getArea().equalsIgnoreCase(req.city()))
                        .findFirst()
                        .orElse(null);
            }
            
            if (pg == null) {
                return ResponseEntity.badRequest().body("No PG found for booking");
            }

            Integer rent = req.rent() != null ? req.rent() : pg.getRent();
            Booking booking = new Booking(user, pg, rent);
            BookingDto.BookingResponse response = bookingService.create(booking);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error creating booking: " + e.getMessage());
        }
    }

    // ── PUT /api/bookings/{id}/confirm ────────────────────────────────────────
    @PutMapping("/{id}/confirm")
    public ResponseEntity<BookingDto.BookingResponse> confirmBooking(@PathVariable String id) {
        try {
            return ResponseEntity.ok(bookingService.confirm(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ── PUT /api/bookings/{id}/cancel ─────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<BookingDto.BookingResponse> cancelBooking(@PathVariable String id) {
        try {
            return ResponseEntity.ok(bookingService.cancel(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    @PutMapping("/{bookingId}/confirm")
public ResponseEntity<BookingDto.BookingResponse> confirm(
        @PathVariable String bookingId) {
    try {
        return ResponseEntity.ok(bookingService.confirm(bookingId));
    } catch (RuntimeException e) {
        return ResponseEntity.notFound().build();
    }
}
}
