package com.bookingservices.dto;

import lombok.Data;

@Data
public class PaymentProcessRequest {
    private Long bookingId;
    private String userId;
    private Double amount;
    private String token;
}