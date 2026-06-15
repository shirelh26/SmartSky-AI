package com.first.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import java.time.LocalDateTime;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne // הרבה הזמנות למשתמש אחד
    @JoinColumn(name = "user_id") 
    private User user;

    @ManyToOne // הרבה הזמנות לטיסה אחת
    @JoinColumn(name = "flight_id") 
    private Flight flight;

    private LocalDateTime bookingDate;

    // קונסטרקטור ריק
    public Booking() {
    }

    // קונסטרקטור מלא - 3 פרמטרים בדיוק כפי שה-Service מצפה
    public Booking(User user, Flight flight, LocalDateTime bookingDate) {
        this.user = user;
        this.flight = flight;
        this.bookingDate = bookingDate;
    }

    // גטרים וסטרים
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }

    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
}