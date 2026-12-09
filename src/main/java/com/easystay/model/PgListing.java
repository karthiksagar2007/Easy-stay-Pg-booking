package com.easystay.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "pg_listings")
public class PgListing {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String area;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(nullable = false)
    private String roomType;

    @Column(nullable = false)
    private Integer rent;

    @Column(nullable = false)
    private Integer availableRooms;

    @Column(nullable = false)
    private Integer bookedRooms;

    @Column(columnDefinition = "TEXT")
    private String amenities;

    @CreationTimestamp
    private LocalDateTime createdAt;

    // ── Constructors ──────────────────────────────────────────────────────────
    public PgListing() {}

    public PgListing(String name, String area, String address, String roomType, 
                     Integer rent, Integer availableRooms, Integer bookedRooms, String amenities) {
        this.name = name;
        this.area = area;
        this.address = address;
        this.roomType = roomType;
        this.rent = rent;
        this.availableRooms = availableRooms;
        this.bookedRooms = bookedRooms;
        this.amenities = amenities;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────
    public String       getId()                   { return id; }
    public void         setId(String id)          { this.id = id; }
    public String       getName()                 { return name; }
    public void         setName(String n)         { this.name = n; }
    public String       getArea()                 { return area; }
    public void         setArea(String a)         { this.area = a; }
    public String       getAddress()              { return address; }
    public void         setAddress(String a)      { this.address = a; }
    public String       getRoomType()             { return roomType; }
    public void         setRoomType(String rt)    { this.roomType = rt; }
    public Integer      getRent()                 { return rent; }
    public void         setRent(Integer r)        { this.rent = r; }
    public Integer      getAvailableRooms()       { return availableRooms; }
    public void         setAvailableRooms(Integer r) { this.availableRooms = r; }
    public Integer      getBookedRooms()          { return bookedRooms; }
    public void         setBookedRooms(Integer b) { this.bookedRooms = b; }
    public String       getAmenities()            { return amenities; }
    public void         setAmenities(String a)    { this.amenities = a; }
    public LocalDateTime getCreatedAt()           { return createdAt; }
}
