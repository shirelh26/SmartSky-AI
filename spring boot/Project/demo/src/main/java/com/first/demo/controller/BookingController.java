package com.first.demo.controller;

import com.first.demo.dto.BookingDTO;
import com.first.demo.service.FlightBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "http://localhost:5173") // מאפשר ל-React לבצע קריאות API בלי חסימות CORS
public class BookingController {

    @Autowired
    private FlightBookingService bookingService;

   
    @PostMapping("/book")
    public ResponseEntity<BookingDTO> bookFlight(@RequestParam Long userId, @RequestParam Long flightId) {
        BookingDTO newBooking = bookingService.createBooking(userId, flightId);
        return ResponseEntity.ok(newBooking);
    }


  @DeleteMapping("/cancel/{bookingId}")
    public ResponseEntity<String> cancelBooking(@PathVariable Long bookingId) {
        boolean isCancelled = bookingService.cancelBooking(bookingId);
        
        if (isCancelled) {
            return ResponseEntity.ok("ההזמנה בוטלה בהצלחה ומספר המקומות בטיסה עודכן!");
        } else {
            return ResponseEntity.status(404).body("ההזמנה לא נמצאה במערכת.");
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingDTO>> getMyFlights(@PathVariable Long userId) {
        List<BookingDTO> myFlights = bookingService.getBookingsByUser(userId);
        return ResponseEntity.ok(myFlights);
    }
}