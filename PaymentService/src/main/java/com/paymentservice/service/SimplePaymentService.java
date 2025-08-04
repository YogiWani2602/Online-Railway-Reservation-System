package com.paymentservice.service;

import com.paymentservice.dto.PaymentRequest;
import com.paymentservice.dto.PaymentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
@Slf4j
public class SimplePaymentService {

    private final Map<String, PaymentResponse> payments = new ConcurrentHashMap<>();

    public PaymentResponse createPayment(PaymentRequest request) {
        try {
            log.info("Creating payment for booking: {}", request.getBookingId());
            
            String paymentIntentId = "pi_" + UUID.randomUUID().toString().substring(0, 24);
            String clientSecret = paymentIntentId + "_secret_" + UUID.randomUUID().toString().substring(0, 10);
            
            PaymentResponse response = new PaymentResponse();
            response.setId(System.currentTimeMillis());
            response.setBookingId(request.getBookingId());
            response.setUserId(request.getUserId());
            response.setAmount(request.getAmount());
            response.setCurrency(request.getCurrency().toUpperCase());
            response.setStripePaymentIntentId(paymentIntentId);
            response.setStatus("SUCCESS");
            response.setPaymentMethod("STRIPE");
            response.setCreatedAt(LocalDateTime.now());
            response.setClientSecret(clientSecret);
            response.setMessage("Payment intent created successfully");

            payments.put(request.getBookingId(), response);
            
            log.info("Payment created successfully with ID: {}", response.getId());
            return response;

        } catch (Exception e) {
            log.error("Error creating payment: {}", e.getMessage(), e);
            PaymentResponse errorResponse = new PaymentResponse();
            errorResponse.setStatus("FAILED");
            errorResponse.setMessage("Payment creation failed: " + e.getMessage());
            return errorResponse;
        }
    }

    public PaymentResponse confirmPayment(String paymentIntentId) {
        try {
            log.info("Confirming payment: {}", paymentIntentId);
            
            PaymentResponse payment = payments.values().stream()
                .filter(p -> paymentIntentId.equals(p.getStripePaymentIntentId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Payment not found"));

            payment.setStatus("SUCCEEDED");
            payment.setStripeChargeId("ch_" + UUID.randomUUID().toString().substring(0, 24));
            payment.setUpdatedAt(LocalDateTime.now());
            
            log.info("Payment confirmed for booking: {}", payment.getBookingId());
            return payment;

        } catch (Exception e) {
            log.error("Error confirming payment: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to confirm payment: " + e.getMessage());
        }
    }

    public PaymentResponse getPaymentByBookingId(String bookingId) {
        PaymentResponse payment = payments.get(bookingId);
        if (payment == null) {
            throw new RuntimeException("Payment not found for booking: " + bookingId);
        }
        return payment;
    }

    public List<PaymentResponse> getPaymentsByUserId(String userId) {
        return payments.values().stream()
            .filter(p -> userId.equals(p.getUserId()))
            .toList();
    }

    public PaymentResponse refundPayment(String bookingId) {
        PaymentResponse payment = payments.get(bookingId);
        if (payment == null) {
            throw new RuntimeException("Payment not found");
        }

        payment.setStatus("REFUNDED");
        payment.setUpdatedAt(LocalDateTime.now());

        log.info("Payment refunded for booking: {}", bookingId);
        return payment;
    }
}