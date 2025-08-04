package com.bookingservices.controller;

import com.bookingservices.dto.UserBookingRequest;
import com.bookingservices.dto.StripeSessionResponse;
import com.bookingservices.service.StripeBookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class StripeBookingController {
    
    private final StripeBookingService stripeBookingService;
    
    @PostMapping("/create-with-stripe")
    public ResponseEntity<?> createBookingWithStripe(@Valid @RequestBody UserBookingRequest request) {
        try {
            log.info("Received booking request: {}", request);
            StripeSessionResponse response = stripeBookingService.createBookingWithStripeSession(request);
            log.info("Successfully created booking with Stripe session: {}", response.sessionId());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error creating booking with Stripe: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                    "error", "Failed to create booking", 
                    "message", e.getMessage(),
                    "details", e.getClass().getSimpleName()
                ));
        }
    }
    
    @PostMapping("/confirm-payment")
    public ResponseEntity<?> confirmPayment(@RequestParam String sessionId) {
        try {
            stripeBookingService.confirmBooking(sessionId);
            return ResponseEntity.ok(Map.of("message", "Payment confirmed successfully"));
        } catch (Exception e) {
            log.error("Error confirming payment: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
        }
    }
}