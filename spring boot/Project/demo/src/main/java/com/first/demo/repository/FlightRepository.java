package com.first.demo.repository;

import com.first.demo.entity.Flight;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {
   
    List<Flight> findByDestinationContainingIgnoreCaseAndPriceLessThanEqual(String destination, double maxPrice);  
}