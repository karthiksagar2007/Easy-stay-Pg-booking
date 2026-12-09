package com.easystay.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "support_tickets")
public class SupportTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    private String category;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    private TicketStatus ticketStatus = TicketStatus.OPEN;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum TicketStatus { OPEN, IN_PROGRESS, RESOLVED, CLOSED }

    // ── Constructors ──────────────────────────────────────────────────────────
    public SupportTicket() {}

    public SupportTicket(String name, String email, String category, String message) {
        this.name     = name;
        this.email    = email;
        this.category = category;
        this.message  = message;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────
    public Long         getId()               { return id; }
    public void         setId(Long id)        { this.id = id; }
    public String       getName()             { return name; }
    public void         setName(String n)     { this.name = n; }
    public String       getEmail()            { return email; }
    public void         setEmail(String e)    { this.email = e; }
    public String       getCategory()         { return category; }
    public void         setCategory(String c) { this.category = c; }
    public String       getMessage()          { return message; }
    public void         setMessage(String m)  { this.message = m; }
    public TicketStatus getTicketStatus()     { return ticketStatus; }
    public void         setTicketStatus(TicketStatus s) { this.ticketStatus = s; }
    public LocalDateTime getCreatedAt()       { return createdAt; }
}
