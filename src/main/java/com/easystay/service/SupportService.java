package com.easystay.service;

import com.easystay.model.SupportTicket;
import com.easystay.repository.SupportTicketRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SupportService {

    private final SupportTicketRepository ticketRepo;

    public SupportService(SupportTicketRepository ticketRepo) {
        this.ticketRepo = ticketRepo;
    }

    // ── Create Support Ticket ────────────────────────────────────────────────
    public SupportTicket create(SupportTicket ticket) {
        return ticketRepo.save(ticket);
    }

    // ── Get All Tickets ──────────────────────────────────────────────────────
    public List<SupportTicket> getAll() {
        return ticketRepo.findAll();
    }

    // ── Get Ticket by ID ─────────────────────────────────────────────────────
    public SupportTicket getById(Long id) {
        return ticketRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Support ticket not found"));
    }

    // ── Update Ticket Status ─────────────────────────────────────────────────
    public SupportTicket updateStatus(Long id, SupportTicket.TicketStatus status) {
        SupportTicket ticket = getById(id);
        ticket.setTicketStatus(status);
        return ticketRepo.save(ticket);
    }

    // ── Delete Ticket ────────────────────────────────────────────────────────
    public void delete(Long id) {
        ticketRepo.deleteById(id);
    }
}
