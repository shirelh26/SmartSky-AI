package com.first.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity // אומר ל-Spring Boot שזו טבלה בבסיס הנתונים
public class Flight {

    @Id // מגדיר את השדה הזה כ-Primary Key (מזהה ייחודי)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // מספר רץ אוטומטי (Auto Increment)
    private Long id;

    private String flightNumber;   // מספר טיסה (למשל LY315)
    private String airline;        // חברת תעופה (למשל אל על)
    private String departureFrom;  // נקודת מוצא (למשל תל אביב)
    private String destination;    // יעד הגעה (למשל לונדון)
    private LocalDateTime departureTime; // תאריך ושעת המראה
    private double price;          // מחיר הכרטיס
    private int availableSeats;    // מספר המקומות הפנויים שנשארו בטיסה

    // 1. קונסטרקטור ריק - חובה עבור ה-Framework (JPA/Hibernate)
    public Flight() {
    }

    // 2. קונסטרקטור מלא - שיהיה לך נוח לייצר טיסות חדשות בקוד
    public Flight(String flightNumber, String airline, String departureFrom, String destination, 
                  LocalDateTime departureTime, double price, int availableSeats) {
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.departureFrom = departureFrom;
        this.destination = destination;
        this.departureTime = departureTime;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    // 3. הגטרים והסתרים (Getters & Setters) - חובה כדי שנוכל לגשת לשדות
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getAirline() {
        return airline;
    }

    public void setAirline(String airline) {
        this.airline = airline;
    }

    public String getDepartureFrom() {
        return departureFrom;
    }

    public void setDepartureFrom(String departureFrom) {
        this.departureFrom = departureFrom;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalDateTime departureTime) {
        this.departureTime = departureTime;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
}