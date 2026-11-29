package com.example.stripe_provider_service.service.interfaces;

import com.example.stripe_provider_service.dto.PaymentReqDto;

public interface CheckoutSession {
    String createPayment(PaymentReqDto paymentReqDto);
}
