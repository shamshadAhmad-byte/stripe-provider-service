package com.example.stripe_provider_service.service.implement;

import org.springframework.stereotype.Service;

import com.example.stripe_provider_service.dto.PaymentReqDto;
import com.example.stripe_provider_service.service.client.StripeServiceClient;
import com.example.stripe_provider_service.service.interfaces.Stripe;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor 
public class StripeService implements Stripe{
    private final StripeServiceClient stripeServiceClient;

    @Override
    public String createPayment(PaymentReqDto paymentReqDto) {
        log.info("Payment creation requested");
        log.info("Payment received body: {}", paymentReqDto);
        String response = stripeServiceClient.createPayment();
        log.info("Payment created successfully: {}", response);
        return "Payment created successfully";
    }
    
}
