package com.paymentservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PaymentResponse {
    
    private Long id;
    private String bookingId;
    private String userId;
    private Double amount;
    private String currency;
    private String stripePaymentIntentId;
    private String stripeChargeId;
    private String status;
    private String paymentMethod;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String failureReason;
    private String clientSecret;
    private String message;
}