package com.bookingservices.dto;

public record StripeSessionResponse(
    String sessionId,
    String checkoutUrl,
    Long bookingId,
    Double totalAmount
) {}