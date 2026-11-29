package com.example.stripe_provider_service.service.client;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Service 
@RequiredArgsConstructor 
@Slf4j
public class StripeServiceClient {
    private final HttpServiceClient httpServiceClient;


    public String createPayment() {
        log.info("Creating Stripe payment");
        String response = httpServiceClient.createPayment().getBody();
        log.info("Stripe payment created successfully");
        return response;
    }
    
}
