package com.easystay.config;

import com.easystay.model.PgListing;
import com.easystay.model.User;
import com.easystay.repository.PgListingRepository;
import com.easystay.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PgListingRepository pgRepo;
    private final UserRepository      userRepo;
    private final PasswordEncoder     passwordEncoder;

    public DataInitializer(PgListingRepository pgRepo,
                           UserRepository userRepo,
                           PasswordEncoder passwordEncoder) {
        this.pgRepo          = pgRepo;
        this.userRepo        = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        seedAdmin();
        seedPgListings();
    }

    // ── Seed Admin User ───────────────────────────────────────────────────────
    private void seedAdmin() {
        var existingAdmin = userRepo.findByEmail("admin@easystay.com");

        if (existingAdmin.isPresent()) {
            // Admin exists - ensure role is ADMIN
            User admin = existingAdmin.get();
            if (admin.getRole() != User.Role.ADMIN) {
                admin.setRole(User.Role.ADMIN);
                admin.setPassword(passwordEncoder.encode("admin@123"));
                userRepo.save(admin);
                System.out.println("✅ Admin role corrected to ADMIN");
            }
        } else {
            // Create new admin user
            User admin = new User(
                    "Admin",
                    "admin@easystay.com",
                    passwordEncoder.encode("admin@123"),
                    User.Role.ADMIN
            );
            userRepo.save(admin);
            System.out.println("✅ Admin created: admin@easystay.com / admin@123");
        }
    }

    // ── Seed PG Listings ──────────────────────────────────────────────────────
    private void seedPgListings() {
        if (pgRepo.count() > 0) return;

        String commonAmenities = "WiFi,Food,Laundry,Security,Power Backup,Water";

        pgRepo.save(new PgListing("Whitefield Nest",        "Whitefield",      "ITPL Main Road, Whitefield",       "3 Sharing", 7000,  20, 8,  commonAmenities));
        pgRepo.save(new PgListing("Whitefield Comfort",     "Whitefield",      "Hoodi Circle, Whitefield",         "Single",    10000, 15, 4,  commonAmenities));
        pgRepo.save(new PgListing("Indiranagar Heights",    "Indiranagar",     "100 Feet Road, Indiranagar",       "3 Sharing", 8500,  18, 6,  commonAmenities));
        pgRepo.save(new PgListing("Indiranagar Elite",      "Indiranagar",     "12th Main, Indiranagar",           "Single",    12000, 10, 2,  commonAmenities));
        pgRepo.save(new PgListing("Koramangala Studios",    "Koramangala",     "5th Block, Koramangala",           "3 Sharing", 9000,  25, 10, commonAmenities));
        pgRepo.save(new PgListing("Koramangala Premium",    "Koramangala",     "8th Block, Koramangala",           "Single",    14000, 12, 3,  commonAmenities));
        pgRepo.save(new PgListing("HSR Residency",          "HSR Layout",      "Sector 2, HSR Layout",             "3 Sharing", 7500,  20, 7,  commonAmenities));
        pgRepo.save(new PgListing("HSR Premium Stays",      "HSR Layout",      "27th Main, HSR Layout",            "4 Sharing", 6000,  30, 12, commonAmenities));
        pgRepo.save(new PgListing("EC Tech PG",             "Electronic City", "Phase 1, Electronic City",         "3 Sharing", 6500,  30, 14, commonAmenities));
        pgRepo.save(new PgListing("EC Comfort Inn",         "Electronic City", "Phase 2, Electronic City",         "4 Sharing", 5500,  35, 18, commonAmenities));
        pgRepo.save(new PgListing("Marathahalli Central",   "Marathahalli",    "Outer Ring Road, Marathahalli",    "3 Sharing", 7000,  22, 9,  commonAmenities));
        pgRepo.save(new PgListing("Marathahalli Deluxe",    "Marathahalli",    "Varthur Road, Marathahalli",       "Single",    11000, 12, 4,  commonAmenities));

        System.out.println("✅ Seeded " + pgRepo.count() + " PG listings.");
    }
}
