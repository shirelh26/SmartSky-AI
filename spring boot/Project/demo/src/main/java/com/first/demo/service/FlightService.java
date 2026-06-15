package com.first.demo.service;

import com.first.demo.dto.FlightDTO;
import com.first.demo.entity.Flight;
import com.first.demo.repository.FlightRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FlightService {

    @Autowired
    private FlightRepository flightRepository;

   
    public List<FlightDTO> getAllFlights() {
        List<Flight> flights = flightRepository.findAll();
        
        List<FlightDTO> dtos = new ArrayList<>();
        
        for (Flight flight : flights) {
            dtos.add(convertToDTO(flight));
        }
        
        return dtos;
    }
    
    
    public FlightDTO getFlightById(Long id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("הטיסה המבוקשת לא נמצאה במערכת"));
        return convertToDTO(flight);
    }

    
    public FlightDTO bookSeat(Long id) {
        Flight flight = flightRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("הטיסה לא נמצאה"));

        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("אזלו המקומות בטיסה זו!");
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);

        Flight updatedFlight = flightRepository.save(flight);

        return convertToDTO(updatedFlight);
    }

    
    private FlightDTO convertToDTO(Flight flight) {
        FlightDTO dto = new FlightDTO();
        dto.setId(flight.getId());
        dto.setFlightNumber(flight.getFlightNumber());
        dto.setAirline(flight.getAirline());
        dto.setDepartureFrom(flight.getDepartureFrom());
        dto.setDestination(flight.getDestination());
        dto.setDepartureTime(flight.getDepartureTime());
        // כאן בעצם הפונקציה שלי יודעת להשתמש בפונקציה של המחיר לפי כמות המקומות שנשאר
        dto.setPrice(getDynamicPrice(flight)); 
        
        dto.setAvailableSeats(flight.getAvailableSeats());
        return dto;
    }

   
    public List<FlightDTO> searchFlights(String destination, double maxPrice) {
        List<Flight> flights = flightRepository.findByDestinationContainingIgnoreCaseAndPriceLessThanEqual(destination, maxPrice);
        return flights.stream()
                      .map(this::convertToDTO) 
                      .collect(Collectors.toList());
    }

    private double getDynamicPrice(Flight flight) {
        double basePrice = flight.getPrice();
        if (flight.getAvailableSeats() <= 10) {
            return basePrice * 1.25;
        }
        return basePrice;
    }
}