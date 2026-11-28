package com.example.stripe_provider_service.service.implement;

import com.example.stripe_provider_service.dto.PaymentReqDto;
import com.example.stripe_provider_service.service.interfaces.Stripe;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class StripeService implements Stripe{

    @Override
    public String createPayment(PaymentReqDto paymentReqDto) {
        log.info("Payment creation requested");

        log.info("Payment recieve body: {}", paymentReqDto);
        return "Payment created successfully";
    }
    
}
