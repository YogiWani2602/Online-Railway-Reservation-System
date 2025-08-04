package com.bookingservices.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public record UserBookingRequest(
    String userId,
    
    @NotBlank(message = "Train ID is required")
    String trainId,
    
    @NotNull(message = "Journey date is required")
    @FutureOrPresent(message = "Journey date must be in present or future")
    LocalDate journeyDate,
    
    @Valid
    @NotEmpty(message = "At least one passenger is required")
    @Size(max = 6, message = "Maximum 6 passengers allowed")
    List<PassengerRequest> passengers
) {}
