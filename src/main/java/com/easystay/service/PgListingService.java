package com.easystay.service;

import com.easystay.model.PgListing;
import com.easystay.repository.PgListingRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PgListingService {

    private final PgListingRepository pgRepo;

    public PgListingService(PgListingRepository pgRepo) {
        this.pgRepo = pgRepo;
    }

    // ── Get All PG Listings ──────────────────────────────────────────────────
    public List<PgListing> getAll() {
        return pgRepo.findAll();
    }

    // ── Get PG Listing by ID ─────────────────────────────────────────────────
    public PgListing getById(String id) {
        return pgRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("PG Listing not found"));
    }

    // ── Get PG Listings by Area ──────────────────────────────────────────────
    public List<PgListing> getByArea(String area) {
        return pgRepo.findByArea(area);
    }

    // ── Create PG Listing ────────────────────────────────────────────────────
    public PgListing create(PgListing pgListing) {
        return pgRepo.save(pgListing);
    }

    // ── Update PG Listing ────────────────────────────────────────────────────
    public PgListing update(String id, PgListing pgListing) {
        PgListing existing = getById(id);
        if (pgListing.getName() != null) existing.setName(pgListing.getName());
        if (pgListing.getArea() != null) existing.setArea(pgListing.getArea());
        if (pgListing.getAddress() != null) existing.setAddress(pgListing.getAddress());
        if (pgListing.getRent() != null) existing.setRent(pgListing.getRent());
        if (pgListing.getAvailableRooms() != null) existing.setAvailableRooms(pgListing.getAvailableRooms());
        return pgRepo.save(existing);
    }

    // ── Delete PG Listing ────────────────────────────────────────────────────
    public void delete(String id) {
        pgRepo.deleteById(id);
    }
}
