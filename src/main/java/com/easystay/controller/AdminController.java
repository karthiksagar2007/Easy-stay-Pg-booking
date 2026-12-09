package com.easystay.controller;

import com.easystay.dto.BookingDto;
import com.easystay.model.SupportTicket;
import com.easystay.model.User;
import com.easystay.repository.SupportTicketRepository;
import com.easystay.repository.UserRepository;
import com.easystay.service.BookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final BookingService          bookingService;
    private final SupportTicketRepository ticketRepo;
    private final UserRepository          userRepo;

    public AdminController(BookingService bookingService,
                           SupportTicketRepository ticketRepo,
                           UserRepository userRepo) {
        this.bookingService = bookingService;
        this.ticketRepo     = ticketRepo;
        this.userRepo       = userRepo;
    }

    // ── GET /api/admin/bookings — all bookings ────────────────────────────────
    @GetMapping("/bookings")
    public ResponseEntity<List<BookingDto.BookingResponse>> allBookings() {
        return ResponseEntity.ok(bookingService.getAll());
    }

    // ── GET /api/admin/users — all registered users (no passwords) ────────────
    @GetMapping("/users")
    public ResponseEntity<List<Map<String, Object>>> allUsers() {
        List<Map<String, Object>> users = userRepo.findAll().stream()
                .map(u -> Map.<String, Object>of(
                        "id",    u.getId(),
                        "name",  u.getName()  != null ? u.getName()  : "",
                        "email", u.getEmail() != null ? u.getEmail() : "",
                        "role",  u.getRole()  != null ? u.getRole().name() : "USER"
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    // ── GET /api/admin/tickets — all support tickets ──────────────────────────
    @GetMapping("/tickets")
    public ResponseEntity<List<SupportTicket>> allTickets() {
        return ResponseEntity.ok(ticketRepo.findAll());
    }

    // ── PUT /api/admin/bookings/{bookingId}/cancel ────────────────────────────
    @PutMapping("/bookings/{bookingId}/cancel")
    public ResponseEntity<BookingDto.BookingResponse> cancelBooking(
            @PathVariable String bookingId) {
        try {
            return ResponseEntity.ok(bookingService.cancel(bookingId));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ── GET /api/admin/stats — dashboard summary ──────────────────────────────
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> stats() {
        List<BookingDto.BookingResponse> bookings = bookingService.getAll();
        long total     = bookings.size();
        long confirmed = bookings.stream().filter(b -> "CONFIRMED".equals(b.getStatus())).count();
        long cancelled = bookings.stream().filter(b -> "CANCELLED".equals(b.getStatus())).count();
        long pending   = bookings.stream().filter(b -> "PENDING".equals(b.getStatus())).count();
        long users     = userRepo.count();
        long tickets   = ticketRepo.count();

        return ResponseEntity.ok(Map.of(
                "totalBookings",  total,
                "confirmed",      confirmed,
                "cancelled",      cancelled,
                "pending",        pending,
                "totalUsers",     users,
                "totalTickets",   tickets
        ));
    }
}
