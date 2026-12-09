package com.easystay.controller;

import com.easystay.model.PgListing;
import com.easystay.service.PgListingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pg")
@CrossOrigin(origins = "*")
public class PgController {

    private final PgListingService pgService;

    public PgController(PgListingService pgService) {
        this.pgService = pgService;
    }

    // ── GET /api/pg — get all PG listings ─────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<PgListing>> getAllPgs() {
        return ResponseEntity.ok(pgService.getAll());
    }

    // ── GET /api/pg/{id} ──────────────────────────────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<PgListing> getPgById(@PathVariable String id) {
        try {
            return ResponseEntity.ok(pgService.getById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ── GET /api/pg/area/{area} ───────────────────────────────────────────────
    @GetMapping("/area/{area}")
    public ResponseEntity<List<PgListing>> getPgsByArea(@PathVariable String area) {
        return ResponseEntity.ok(pgService.getByArea(area));
    }

    // ── POST /api/pg ──────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<PgListing> createPg(@RequestBody PgListing pgListing) {
        return ResponseEntity.ok(pgService.create(pgListing));
    }

    // ── PUT /api/pg/{id} ───────────────────────────────────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<PgListing> updatePg(@PathVariable String id, @RequestBody PgListing pgListing) {
        try {
            return ResponseEntity.ok(pgService.update(id, pgListing));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ── DELETE /api/pg/{id} ────────────────────────────────────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePg(@PathVariable String id) {
        try {
            pgService.delete(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
