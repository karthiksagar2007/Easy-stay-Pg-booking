package com.easystay.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthDto {

    // ── Register Request ──────────────────────────────────────────────────────
    public record RegisterRequest(
            String name,
            String email,
            String password,
            String confirmPassword
    ) {}

    // ── Login Request ─────────────────────────────────────────────────────────
    public record LoginRequest(
            String email,
            String password
    ) {}

    // ── Auth Response ─────────────────────────────────────────────────────────
    public record AuthResponse(
            String id,
            String name,
            String email,
            String role,
            String token
    ) {}
}
