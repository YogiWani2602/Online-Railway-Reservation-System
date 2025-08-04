package com.bookingservices.service;

import com.bookingservices.dto.UserBookingRequest;
import com.bookingservices.dto.UserBookingResponse;
import com.bookingservices.dto.PassengerResponse;
import com.bookingservices.entity.UserBooking;
import com.bookingservices.entity.Passenger;
import com.bookingservices.repository.BookingRepository;
import com.bookingservices.feignclient.PaymentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingServiceImpl implements BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;

    @Override
    public UserBookingResponse bookTicket(UserBookingRequest request) {
        // Generate PNR
        String pnr = "PNR" + System.currentTimeMillis();
        
        // Calculate total fare (assuming ₹500 per passenger)
        double totalFare = request.passengers().size() * 500.0;
        
        // Create UserBooking entity
        UserBooking booking = new UserBooking();
        booking.setUserId(request.userId());
        booking.setTrainId(request.trainId());
        booking.setJourneyDate(request.journeyDate());
        booking.setTotalFare(totalFare);
        booking.setPnr(pnr);
        booking.setStatus("CONFIRMED");
        
        // Create passengers
        List<Passenger> passengers = request.passengers().stream()
            .map(p -> {
                Passenger passenger = new Passenger();
                passenger.setName(p.name());
                passenger.setAge(p.age());
                passenger.setGender(p.gender());
                passenger.setBooking(booking);
                return passenger;
            })
            .collect(Collectors.toList());
        
        booking.setPassengers(passengers);
        
        // Save booking
        UserBooking savedBooking = bookingRepository.save(booking);
        
        // Convert to response
        List<PassengerResponse> passengerResponses = savedBooking.getPassengers().stream()
            .map(p -> new PassengerResponse(p.getName(), p.getAge(), p.getGender()))
            .collect(Collectors.toList());
        
        return new UserBookingResponse(
            savedBooking.getUserId(),
            savedBooking.getTrainId(),
            savedBooking.getJourneyDate(),
            savedBooking.getTotalFare(),
            savedBooking.getPnr(),
            passengerResponses
        );
    }

    @Override
    public List<UserBookingResponse> getAllBookings() {
        List<UserBooking> bookings = bookingRepository.findAll();
        return bookings.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }

    @Override
    public UserBookingResponse getBookingByPnr(String pnr) {
        UserBooking booking = bookingRepository.findByPnr(pnr)
            .orElseThrow(() -> new RuntimeException("Booking not found with PNR: " + pnr));
        return convertToResponse(booking);
    }

    @Override
    public void cancelBooking(Long bookingId) {
        UserBooking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));
        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);
    }

    @Override
    public PaymentResponse processPayment(Long bookingId, String userId, Double amount, String token) {
        // Mock payment response
        PaymentResponse response = new PaymentResponse();
        response.setStatus("SUCCESS");
        response.setMessage("Payment processed successfully");
        return response;
    }
    
    private UserBookingResponse convertToResponse(UserBooking booking) {
        List<PassengerResponse> passengers = booking.getPassengers().stream()
            .map(p -> new PassengerResponse(p.getName(), p.getAge(), p.getGender()))
            .collect(Collectors.toList());
        
        return new UserBookingResponse(
            booking.getUserId(),
            booking.getTrainId(),
            booking.getJourneyDate(),
            booking.getTotalFare(),
            booking.getPnr(),
            passengers
        );
    }
}