package com.first.demo.service;

import com.first.demo.dto.BookingDTO;
import com.first.demo.entity.Booking;
import com.first.demo.entity.Flight;
import com.first.demo.entity.User;
import com.first.demo.repository.BookingRepository;
import com.first.demo.repository.FlightRepository;
import com.first.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Optional;


@Service
public class FlightBookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public BookingDTO createBooking(Long userId, Long flightId) {
        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));
        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats on this flight!");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight); 

        Booking booking = new Booking(user, flight, LocalDateTime.now());
        Booking savedBooking = bookingRepository.save(booking);

        return convertToDTO(savedBooking);
    }
// כאן בעצם הפונקציה שמראה למשתמש את הטיסות שהזמין
    public List<BookingDTO> getBookingsByUser(Long userId) {
        return bookingRepository.findByUserId(userId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private BookingDTO convertToDTO(Booking booking) {
        BookingDTO dto = new BookingDTO();
        dto.setId(booking.getId());
        dto.setUserId(booking.getUser().getId());
        
        String firstName = booking.getUser().getFirstName() != null ? booking.getUser().getFirstName() : "";
        String lastName = booking.getUser().getLastName() != null ? booking.getUser().getLastName() : "";
        dto.setPassengerName((firstName + " " + lastName).trim());
        
        dto.setFlightId(booking.getFlight().getId());
        dto.setDestination(booking.getFlight().getDestination());
        dto.setBookingDate(booking.getBookingDate());
        return dto;
    }
 @Transactional
    public boolean cancelBooking(Long bookingId) {
        Optional<Booking> bookingOptional = bookingRepository.findById(bookingId);
        
        if (bookingOptional.isPresent()) {
            Booking booking = bookingOptional.get();
            Flight flight = booking.getFlight();
            
            flight.setAvailableSeats(flight.getAvailableSeats() + 1);
            flightRepository.save(flight);
        
            bookingRepository.delete(booking);
            return true;
        }
        
        return false; 
}

}