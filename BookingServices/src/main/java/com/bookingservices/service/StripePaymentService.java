package com.bookingservices.service;

import com.bookingservices.dto.PaymentRequestDto;
import com.bookingservices.entity.UserBooking;
import com.bookingservices.repository.BookingRepository;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.model.checkout.Session;
import com.stripe.param.PaymentIntentCreateParams;
import com.stripe.param.checkout.SessionCreateParams;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Slf4j
public class StripePaymentService {
    
    private final BookingRepository bookingRepository;
    
    @Value("${stripe.publishable.key:pk_test_51Rq6AMIsRTLgD7xwWA4C2sjVZKzgDAzXclfoAzw0QshTRVFGxCRwfWreuG6lk5VSFj11loh4C50LuRe3XBkHo3IC00GM6kUbXm}")
    private String publishableKey;
    
    public String getPublishableKey() {
        return publishableKey;
    }
    
    public Session createCheckoutSession(Long bookingId) throws StripeException {
        UserBooking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        SessionCreateParams params = SessionCreateParams.builder()
            .setMode(SessionCreateParams.Mode.PAYMENT)
            .setSuccessUrl("http://localhost:4200/payment/success?session_id={CHECKOUT_SESSION_ID}")
            .setCancelUrl("http://localhost:4200/payment/cancel")
            .addLineItem(
                SessionCreateParams.LineItem.builder()
                    .setQuantity(1L)
                    .setPriceData(
                        SessionCreateParams.LineItem.PriceData.builder()
                            .setCurrency("inr")
                            .setUnitAmount((long) (booking.getTotalFare() * 100)) // Convert to paise
                            .setProductData(
                                SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                    .setName("Train Booking - " + booking.getTrainId())
                                    .setDescription("Journey Date: " + booking.getJourneyDate())
                                    .build()
                            )
                            .build()
                    )
                    .build()
            )
            .putMetadata("bookingId", bookingId.toString())
            .build();
        
        Session session = Session.create(params);
        
        // Update booking with session ID
        booking.setStripeSessionId(session.getId());
        bookingRepository.save(booking);
        
        return session;
    }
    
    public PaymentIntent createPaymentIntent(PaymentRequestDto request) throws StripeException {
        UserBooking booking = bookingRepository.findById(request.getBookingId())
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
            .setAmount((long) (request.getAmount() * 100)) // Convert to paise
            .setCurrency(request.getCurrency())
            .setPaymentMethod(request.getPaymentMethodId())
            .setConfirmationMethod(PaymentIntentCreateParams.ConfirmationMethod.MANUAL)
            .setConfirm(true)
            .putMetadata("bookingId", request.getBookingId().toString())
            .build();
        
        PaymentIntent paymentIntent = PaymentIntent.create(params);
        
        // Update booking with payment intent ID
        booking.setStripePaymentIntentId(paymentIntent.getId());
        bookingRepository.save(booking);
        
        return paymentIntent;
    }
    
    public void confirmPayment(String sessionId) {
        try {
            Session session = Session.retrieve(sessionId);
            String bookingId = session.getMetadata().get("bookingId");
            
            if (bookingId != null) {
                UserBooking booking = bookingRepository.findById(Long.parseLong(bookingId))
                    .orElseThrow(() -> new RuntimeException("Booking not found"));
                
                booking.setStatus("CONFIRMED");
                booking.setPnr("PNR" + System.currentTimeMillis());
                bookingRepository.save(booking);
                
                log.info("Payment confirmed for booking: {}", bookingId);
            }
        } catch (StripeException e) {
            log.error("Error confirming payment: {}", e.getMessage());
            throw new RuntimeException("Payment confirmation failed");
        }
    }
}