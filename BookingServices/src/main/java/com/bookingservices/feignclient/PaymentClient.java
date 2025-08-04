package com.bookingservices.feignclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PaymentService", path = "/payments")
public interface PaymentClient {

    @PostMapping("/process")
    ResponseEntity<PaymentResponse> processPayment(@RequestBody PaymentRequest paymentRequest);
    
    @GetMapping("/booking/{bookingId}")
    ResponseEntity<PaymentResponse> getPaymentByBookingId(@PathVariable Long bookingId);
}