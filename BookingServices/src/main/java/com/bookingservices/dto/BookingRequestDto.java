package com.bookingservices.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class BookingRequestDto {

    @Valid
    @NotNull
    private UserDto user;

    @NotBlank
    private String trainId;

    // Added fields for train details
    @NotBlank
    private String trainName;

    @NotBlank
    private String source;

    @NotBlank
    private String destination;

    @NotNull
    @FutureOrPresent
    private LocalDate journeyDate;

    @Valid
    @NotEmpty
    private List<PassengerDto> passengers;

    @Data
    public static class UserDto {
        @NotBlank private String username;
        @NotBlank private String email;
        @NotBlank private String phoneNumber;
        @NotBlank private String fullName;
    }

    @Data
    public static class PassengerDto {
        @NotBlank private String name;
        @NotNull private Integer age;
        @NotBlank private String gender;
    }
}