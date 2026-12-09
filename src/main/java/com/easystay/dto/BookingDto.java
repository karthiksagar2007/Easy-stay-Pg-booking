package com.easystay.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BookingDto {

    // ── Booking Request ───────────────────────────────────────────────────────
    public record BookingRequest(
            String city,
            String pgListingId,
            String userName,
            String userPhone,
            String userEmail,
            String duration,
            String sharingType,
            Integer members,
            Integer budget,
            Integer rent
    ) {}

    // ── Booking Response ──────────────────────────────────────────────────────
    public static class BookingResponse {
        private final String id;
        private final String userId;
        private final String userName;
        private final String pgListingId;
        private final String pgName;
        private final String pgArea;
        private final String status;
        private final Integer rent;
        private final LocalDateTime createdAt;
        private final LocalDateTime confirmedAt;
        private final LocalDateTime cancelledAt;

        public BookingResponse(String id, String userId, String userName, String pgListingId,
                             String pgName, String pgArea, String status, Integer rent,
                             LocalDateTime createdAt, LocalDateTime confirmedAt, LocalDateTime cancelledAt) {
            this.id = id;
            this.userId = userId;
            this.userName = userName;
            this.pgListingId = pgListingId;
            this.pgName = pgName;
            this.pgArea = pgArea;
            this.status = status;
            this.rent = rent;
            this.createdAt = createdAt;
            this.confirmedAt = confirmedAt;
            this.cancelledAt = cancelledAt;
        }

        public String getId() { return id; }
        public String getUserId() { return userId; }
        public String getUserName() { return userName; }
        public String getPgListingId() { return pgListingId; }
        public String getPgName() { return pgName; }
        public String getPgArea() { return pgArea; }
        public String getStatus() { return status; }
        public Integer getRent() { return rent; }
        public LocalDateTime getCreatedAt() { return createdAt; }
        public LocalDateTime getConfirmedAt() { return confirmedAt; }
        public LocalDateTime getCancelledAt() { return cancelledAt; }
    }
}
