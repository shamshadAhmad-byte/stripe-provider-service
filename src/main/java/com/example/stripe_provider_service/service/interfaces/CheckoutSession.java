package com.example.stripe_provider_service.service.interfaces;

import com.example.stripe_provider_service.dto.PaymentReqDto;
import com.example.stripe_provider_service.dto.PaymentResDto;

public interface CheckoutSession {
    PaymentResDto createPayment(PaymentReqDto paymentReqDto);
}
