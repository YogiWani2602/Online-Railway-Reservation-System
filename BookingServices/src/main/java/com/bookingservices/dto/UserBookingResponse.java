package com.bookingservices.dto;

import java.time.LocalDate;
import java.util.List;

public record UserBookingResponse(
    String userId,
    String trainId,
    LocalDate journeyDate,
    double totalFare,
    String pnr,
    List<PassengerResponse> passengers
) {}
