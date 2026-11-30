package com.example.stripe_provider_service.service.implement;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.stripe_provider_service.dto.HttpRequest;
import com.example.stripe_provider_service.dto.PaymentReqDto;
import com.example.stripe_provider_service.dto.PaymentResDto;
import com.example.stripe_provider_service.service.client.StripeServiceClient;
import com.example.stripe_provider_service.service.helper.CheckoutSessionHelper;
import com.example.stripe_provider_service.service.helper.PrepareHttpResponse;
import com.example.stripe_provider_service.service.interfaces.CheckoutSession;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CheckoutSessionService implements CheckoutSession {
    private final StripeServiceClient stripeServiceClient;
    private final CheckoutSessionHelper checkoutSessionHelper;
    private final PrepareHttpResponse prepareHttpResponse;


    @Value("${stripe.api.base-url}")
    private String stripeApiBaseUrl;

    @Override
    public PaymentResDto createPayment(PaymentReqDto paymentReqDto) {
        log.info("Payment creation requested");
        log.info("Payment received body: {}", paymentReqDto);

        HttpRequest httpRequest = checkoutSessionHelper.createHttpRequest(stripeApiBaseUrl, paymentReqDto);
        
        ResponseEntity<String> stripeResponse = stripeServiceClient.createPayment(httpRequest);
        PaymentResDto response = prepareHttpResponse.prepareResponse(stripeResponse);
        
        log.info("Payment created successfully");
        return response;
    }


}

