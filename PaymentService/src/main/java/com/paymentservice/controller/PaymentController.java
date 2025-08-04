package com.paymentservice.controller;

import com.paymentservice.dto.PaymentRequest;
import com.paymentservice.dto.PaymentResponse;
import com.paymentservice.service.SimplePaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Slf4j
public class PaymentController {

    private final SimplePaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<PaymentResponse> createPayment(@Valid @RequestBody PaymentRequest request) {
        log.info("Creating payment for booking: {}", request.getBookingId());
        try {
            PaymentResponse response = paymentService.createPayment(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error creating payment: {}", e.getMessage());
            PaymentResponse errorResponse = new PaymentResponse();
            errorResponse.setStatus("FAILED");
            errorResponse.setMessage("Payment creation failed: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @PostMapping("/confirm/{paymentIntentId}")
    public ResponseEntity<PaymentResponse> confirmPayment(@PathVariable String paymentIntentId) {
        log.info("Confirming payment: {}", paymentIntentId);
        try {
            PaymentResponse response = paymentService.confirmPayment(paymentIntentId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error confirming payment: {}", e.getMessage());
            PaymentResponse errorResponse = new PaymentResponse();
            errorResponse.setStatus("FAILED");
            errorResponse.setMessage("Payment confirmation failed: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping("/booking/{bookingId}")
    public ResponseEntity<PaymentResponse> getPaymentByBookingId(@PathVariable String bookingId) {
        try {
            PaymentResponse response = paymentService.getPaymentByBookingId(bookingId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error getting payment: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PaymentResponse>> getPaymentsByUserId(@PathVariable String userId) {
        try {
            List<PaymentResponse> responses = paymentService.getPaymentsByUserId(userId);
            return ResponseEntity.ok(responses);
        } catch (Exception e) {
            log.error("Error getting user payments: {}", e.getMessage());
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/refund/{bookingId}")
    public ResponseEntity<PaymentResponse> refundPayment(@PathVariable String bookingId) {
        try {
            PaymentResponse response = paymentService.refundPayment(bookingId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error refunding payment: {}", e.getMessage());
            PaymentResponse errorResponse = new PaymentResponse();
            errorResponse.setStatus("FAILED");
            errorResponse.setMessage("Refund failed: " + e.getMessage());
            return ResponseEntity.status(500).body(errorResponse);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("PaymentService is running on port 8084");
    }
}