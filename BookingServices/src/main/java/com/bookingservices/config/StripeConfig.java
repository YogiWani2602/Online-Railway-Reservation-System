package com.bookingservices.config;

import com.stripe.Stripe;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;

@Configuration
public class StripeConfig {
    
    @Value("${stripe.secret.key:sk_test_51Rq6AMIsRTLgD7xwsyNbVcON6TbsAeFN95cWsD7ru0zFxVdDVtJDHXKp77MxDazIrFIrF3I34iAZlEIuswhKlG3M004m2ytclS}")
    private String secretKey;
    
    @PostConstruct
    public void init() {
        Stripe.apiKey = secretKey;
    }
}