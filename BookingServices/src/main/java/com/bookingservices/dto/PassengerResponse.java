package com.bookingservices.dto;

public record PassengerResponse(
    String name,
    int age,
    String gender
) {}