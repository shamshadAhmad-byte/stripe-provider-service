package com.example.stripe_provider_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stripe_provider_service.dto.PaymentReqDto;
import com.example.stripe_provider_service.service.interfaces.Stripe;

import lombok.RequiredArgsConstructor;

@RestController()
@RequestMapping("/v1/checkout/sessions")
@RequiredArgsConstructor 
public class StripeController {
    private final Stripe stripeservice;

    @PostMapping
    public String createPayment(@RequestBody PaymentReqDto paymentReqDto) {
        return stripeservice.createPayment(paymentReqDto);
    }
}
