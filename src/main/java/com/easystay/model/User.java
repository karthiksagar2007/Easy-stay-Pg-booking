package com.easystay.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    @CreationTimestamp
    private LocalDateTime createdAt;

    public enum Role { USER, ADMIN }

    // ── Constructors ──────────────────────────────────────────────────────────
    public User() {}

    public User(String name, String email, String password, Role role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────
    public String       getId()              { return id; }
    public void         setId(String id)     { this.id = id; }
    public String       getName()            { return name; }
    public void         setName(String n)    { this.name = n; }
    public String       getEmail()           { return email; }
    public void         setEmail(String e)   { this.email = e; }
    public String       getPassword()        { return password; }
    public void         setPassword(String p) { this.password = p; }
    public Role         getRole()            { return role; }
    public void         setRole(Role r)      { this.role = r; }
    public LocalDateTime getCreatedAt()      { return createdAt; }
}
