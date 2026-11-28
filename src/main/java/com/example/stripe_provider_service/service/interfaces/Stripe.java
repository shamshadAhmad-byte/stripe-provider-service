package com.example.stripe_provider_service.service.interfaces;

import com.example.stripe_provider_service.dto.PaymentReqDto;

public interface Stripe {
    String createPayment(PaymentReqDto paymentReqDto);
}
