package com.example.stripe_provider_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stripe_provider_service.dto.PaymentReqDto;
import com.example.stripe_provider_service.dto.PaymentResDto;
import com.example.stripe_provider_service.service.implement.CheckoutSessionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/v1/checkout/sessions")
@RequiredArgsConstructor 
public class CheckoutSessionController {
    private final CheckoutSessionService stripeservice;

    @PostMapping
    public PaymentResDto createPayment(@RequestBody PaymentReqDto paymentReqDto) {
        return stripeservice.createPayment(paymentReqDto);
    }
}
