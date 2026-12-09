package com.easystay.controller;

import com.easystay.dto.AuthDto;
import com.easystay.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // ── POST /api/auth/register ───────────────────────────────────────────────
    @PostMapping("/register")
    public ResponseEntity<AuthDto.AuthResponse> register(@RequestBody AuthDto.RegisterRequest req) {
        try {
            if (req == null || req.email() == null || req.password() == null) {
                return ResponseEntity.badRequest().build();
            }
            AuthDto.AuthResponse response = authService.register(req);
            if (response.token() == null || response.token().isEmpty()) {
                return ResponseEntity.status(409).build();
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Register error: " + e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }

    // ── POST /api/auth/login ──────────────────────────────────────────────────
    @PostMapping("/login")
    public ResponseEntity<AuthDto.AuthResponse> login(@RequestBody AuthDto.LoginRequest req) {
        try {
            if (req == null || req.email() == null || req.password() == null) {
                return ResponseEntity.badRequest().build();
            }
            AuthDto.AuthResponse response = authService.login(req);
            if (response.token() == null || response.token().isEmpty()) {
                return ResponseEntity.status(401).build();
            }
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Login error: " + e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }
}
