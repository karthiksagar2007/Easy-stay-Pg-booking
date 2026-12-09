package com.easystay.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "pg_id", nullable = false)
    private PgListing pgListing;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status = BookingStatus.PENDING;

    @Column(nullable = false)
    private Integer rent;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime confirmedAt;
    private LocalDateTime cancelledAt;

    public enum BookingStatus { PENDING, CONFIRMED, CANCELLED }

    // ── Constructors ──────────────────────────────────────────────────────────
    public Booking() {}

    public Booking(User user, PgListing pgListing, Integer rent) {
        this.user = user;
        this.pgListing = pgListing;
        this.rent = rent;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────
    public String           getId()                       { return id; }
    public void             setId(String id)              { this.id = id; }
    public User             getUser()                     { return user; }
    public void             setUser(User u)               { this.user = u; }
    public PgListing        getPgListing()                { return pgListing; }
    public void             setPgListing(PgListing p)     { this.pgListing = p; }
    public BookingStatus    getStatus()                   { return status; }
    public void             setStatus(BookingStatus s)    { this.status = s; }
    public Integer          getRent()                     { return rent; }
    public void             setRent(Integer r)            { this.rent = r; }
    public LocalDateTime    getCreatedAt()                { return createdAt; }
    public LocalDateTime    getConfirmedAt()              { return confirmedAt; }
    public void             setConfirmedAt(LocalDateTime c) { this.confirmedAt = c; }
    public LocalDateTime    getCancelledAt()              { return cancelledAt; }
    public void             setCancelledAt(LocalDateTime c) { this.cancelledAt = c; }
}
