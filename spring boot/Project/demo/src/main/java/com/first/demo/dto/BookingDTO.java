package com.first.demo.dto;

import java.time.LocalDateTime;

public class BookingDTO {

    private Long id;
    private Long userId;        // נחזיר רק את ה-ID של המשתמש, לא את כל הפרטים שלו
    private String passengerName; // שילוב של שם פרטי ומשפחה שיהיה נוח לקליינט
    private Long flightId;      // ה-ID של הטיסה
    private String destination; // יעד הטיסה (כדי להציג בקלות על המסך)
    private LocalDateTime bookingDate;

    // קונסטרקטור ריק
    public BookingDTO() {
    }

    // גטרים וסטרים
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public Long getFlightId() { return flightId; }
    public void setFlightId(Long flightId) { this.flightId = flightId; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }
}
