package com.bookingservices.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDto {
    
    private Long bookingId;
    private String pnr;
    private String trainId;
    private String trainName;
    private String source;
    private String destination;
    private LocalDate journeyDate;
    private Double totalFare;
    private String status;
    private LocalDateTime createdAt;
    private UserResponseDto user;
    private List<PassengerResponseDto> passengers;
    private String stripeSessionId;
    private String checkoutUrl;
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserResponseDto {
        private Long id;
        private String username;
        private String email;
        private String phoneNumber;
        private String fullName;
    }
    
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PassengerResponseDto {
        private Long id;
        private String name;
        private Integer age;
        private String gender;
        private String seatNumber;
        private String seatPreference;
    }
}