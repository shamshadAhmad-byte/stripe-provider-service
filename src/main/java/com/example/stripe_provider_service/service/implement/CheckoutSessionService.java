package com.example.stripe_provider_service.service.implement;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.example.stripe_provider_service.dto.HttpRequest;
import com.example.stripe_provider_service.dto.PaymentReqDto;
import com.example.stripe_provider_service.service.client.StripeServiceClient;
import com.example.stripe_provider_service.service.interfaces.CheckoutSession;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CheckoutSessionService implements CheckoutSession {
    private final StripeServiceClient stripeServiceClient;


    @Value("${stripe.api.base-url}")
    private String stripeApiBaseUrl;

    @Override
    public String createPayment(PaymentReqDto paymentReqDto) {
        log.info("Payment creation requested");
        log.info("Payment received body: {}", paymentReqDto);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();

        // Checkout mode
        formData.add("mode", "payment");

        // Success URL
        formData.add(
                "success_url",
                "https://example.com/success");

        // Product currency
        formData.add(
                "line_items[0][price_data][currency]",
                "eur");

        // Product name
        formData.add(
                "line_items[0][price_data][product_data][name]",
                "alpha");

        // Amount (2000 cents = €20.00)
        formData.add(
                "line_items[0][price_data][unit_amount]",
                "2000");

        // Quantity
        formData.add(
                "line_items[0][quantity]",
                "2");
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setMethod(HttpMethod.POST);
        httpRequest.setUrl(stripeApiBaseUrl);
        httpRequest.setHeaders(headers);
        httpRequest.setBody(formData);
        String response = stripeServiceClient.createPayment(httpRequest);
        log.info("Payment created successfully: {}", response);
        return "Payment created successfully";
    }

}
