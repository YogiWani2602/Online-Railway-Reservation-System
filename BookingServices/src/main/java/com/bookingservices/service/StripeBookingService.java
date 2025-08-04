package com.bookingservices.service;

import com.bookingservices.dto.UserBookingRequest;
import com.bookingservices.dto.StripeSessionResponse;
import com.bookingservices.entity.UserBooking;
import com.bookingservices.entity.Passenger;
import com.bookingservices.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class StripeBookingService {

    private final BookingRepository bookingRepository;

    @Transactional
    public StripeSessionResponse createBookingWithStripeSession(UserBookingRequest request) {
        try {
            log.info("Creating booking for user: {}", request.userId());
            
            // Validate request
            if (request.passengers() == null || request.passengers().isEmpty()) {
                throw new IllegalArgumentException("At least one passenger is required");
            }
            
            // Calculate total fare (₹500 per passenger)
            double totalFare = request.passengers().size() * 500.0;
            
            // Create booking
            UserBooking booking = new UserBooking();
            booking.setUserId(request.userId() != null ? request.userId() : "guest");
            booking.setTrainId(request.trainId());
            booking.setJourneyDate(request.journeyDate());
            booking.setTotalFare(totalFare);
            booking.setStatus("PENDING");
            
            // Create passengers
            List<Passenger> passengers = request.passengers().stream()
                .map(p -> {
                    if (p.name() == null || p.name().trim().isEmpty()) {
                        throw new IllegalArgumentException("Passenger name cannot be empty");
                    }
                    if (p.age() == null || p.age() < 1 || p.age() > 120) {
                        throw new IllegalArgumentException("Invalid passenger age: " + p.age());
                    }
                    
                    Passenger passenger = new Passenger();
                    passenger.setName(p.name().trim());
                    passenger.setAge(p.age());
                    passenger.setGender(p.gender() != null ? p.gender() : "OTHER");
                    passenger.setBooking(booking);
                    return passenger;
                })
                .collect(Collectors.toList());
            
            booking.setPassengers(passengers);
            
            // Save booking (passengers saved via cascade)
            UserBooking savedBooking = bookingRepository.save(booking);
            log.info("Booking saved with ID: {}", savedBooking.getBookingId());
            
            // Create mock Stripe session
            String sessionId = "cs_test_" + UUID.randomUUID().toString().substring(0, 24);
            String checkoutUrl = "http://localhost:4200/payment?sessionId=" + sessionId + "&bookingId=" + savedBooking.getBookingId();
            
            log.info("Booking created with ID: {} and Stripe session: {}", savedBooking.getBookingId(), sessionId);
            
            return new StripeSessionResponse(
                sessionId,
                checkoutUrl,
                savedBooking.getBookingId(),
                totalFare
            );
                
        } catch (Exception e) {
            log.error("Error creating booking: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to create booking: " + e.getMessage());
        }
    }

    @Transactional
    public void confirmBooking(String sessionId) {
        UserBooking booking = bookingRepository.findByPnr(sessionId)
            .orElseThrow(() -> new RuntimeException("Booking not found for session: " + sessionId));
        
        booking.setStatus("CONFIRMED");
        booking.setPnr("PNR" + System.currentTimeMillis());
        bookingRepository.save(booking);
        
        log.info("Booking confirmed with PNR: {}", booking.getPnr());
    }
}