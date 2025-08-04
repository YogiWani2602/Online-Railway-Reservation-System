package com.bookingservices.controller;

import com.bookingservices.dto.BookingRequestDto;
import com.bookingservices.dto.BookingResponseDto;
import com.bookingservices.dto.PaymentRequestDto;
import com.bookingservices.entity.UserBooking;
import com.bookingservices.service.BookingManagementService;
import com.bookingservices.service.StripePaymentService;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class BookingManagementController {
    
    private final BookingManagementService bookingService;
    private final StripePaymentService stripePaymentService;
    
    @PostMapping("/create")
    public ResponseEntity<?> createBooking(@Valid @RequestBody BookingRequestDto request) {
        try {
            BookingResponseDto response = bookingService.createBooking(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error creating booking: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<BookingResponseDto>> getAllBookings() {
        List<BookingResponseDto> bookings = bookingService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }
    
@GetMapping("/user/{userId}")
public ResponseEntity<List<UserBooking>> getBookingsByUser(@PathVariable String userId) {
    List<UserBooking> bookings = bookingService.getBookingsByUserId(userId);
    if (bookings.isEmpty()) {
        return ResponseEntity.noContent().build();
    }
    return ResponseEntity.ok(bookings);
}

    @GetMapping("/pnr/{pnr}")
    public ResponseEntity<?> getBookingByPnr(@PathVariable String pnr) {
        try {
            BookingResponseDto booking = bookingService.getBookingByPnr(pnr);
            return ResponseEntity.ok(booking);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    @PutMapping("/cancel/{bookingId}")
    public ResponseEntity<?> cancelBooking(@PathVariable Long bookingId) {
        try {
            bookingService.cancelBooking(bookingId);
            return ResponseEntity.ok(Map.of("message", "Booking cancelled successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    @GetMapping("/stripe/config")
    public ResponseEntity<Map<String, String>> getStripeConfig() {
        Map<String, String> config = new HashMap<>();
        config.put("publishableKey", stripePaymentService.getPublishableKey());
        return ResponseEntity.ok(config);
    }
    
    @PostMapping("/payment/create-intent")
    public ResponseEntity<?> createPaymentIntent(@Valid @RequestBody PaymentRequestDto request) {
        try {
            PaymentIntent paymentIntent = stripePaymentService.createPaymentIntent(request);
            Map<String, Object> response = new HashMap<>();
            response.put("clientSecret", paymentIntent.getClientSecret());
            response.put("status", paymentIntent.getStatus());
            return ResponseEntity.ok(response);
        } catch (StripeException e) {
            log.error("Stripe error: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("Error creating payment intent: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    @PostMapping("/payment/confirm")
    public ResponseEntity<?> confirmPayment(@RequestParam String sessionId) {
        try {
            stripePaymentService.confirmPayment(sessionId);
            return ResponseEntity.ok(Map.of("message", "Payment confirmed successfully"));
        } catch (Exception e) {
            log.error("Error confirming payment: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", e.getMessage()));
        }
    }
    
    @PostMapping("/webhook/stripe")
    public ResponseEntity<String> handleStripeWebhook(@RequestBody String payload, 
                                                     @RequestHeader("Stripe-Signature") String sigHeader) {
        // Webhook handling for production use
        log.info("Received Stripe webhook");
        return ResponseEntity.ok("OK");
    }
}