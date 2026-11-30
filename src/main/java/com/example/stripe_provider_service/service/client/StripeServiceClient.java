package com.example.stripe_provider_service.service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.stripe_provider_service.dto.HttpRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class StripeServiceClient {
    private final HttpServiceClient httpServiceClient;

    @Value("${stripe.api.key:}")
    private String stripeApiKey;

    public ResponseEntity<String> createPayment(HttpRequest httpRequest) {
        log.info("Creating Stripe payment");

        HttpHeaders headers = new HttpHeaders();
        if (httpRequest.getHeaders() != null) {
            headers.addAll(httpRequest.getHeaders());
        }
        headers.setBearerAuth(stripeApiKey);
        httpRequest.setHeaders(headers);

        ResponseEntity<String> response = httpServiceClient.createPayment(httpRequest);
        log.info("Stripe payment created successfully");
        return response;
    }

}
