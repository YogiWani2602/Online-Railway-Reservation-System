package com.bookingservices.feignclient;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {
    
    private Long bookingId;
    
    private String userId;
    
    private Double amount;
    
    private String currency;
    
    private String token;
}