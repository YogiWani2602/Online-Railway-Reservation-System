package com.bookingservices.service;

import com.bookingservices.dto.UserBookingRequest;
import com.bookingservices.dto.UserBookingResponse;
import com.bookingservices.feignclient.PaymentResponse;

import java.util.List;

public interface BookingService {
    UserBookingResponse bookTicket(UserBookingRequest request);
    List<UserBookingResponse> getAllBookings();
    UserBookingResponse getBookingByPnr(String pnr);

    void cancelBooking(Long bookingId);
    PaymentResponse processPayment(Long bookingId, String userId, Double amount, String token);
}