package com.example.stripe_provider_service.service.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class HttpServiceClient {
    private final RestClient restClient;
@Value ("${stripe.api.key}")
    private String stripeApiKey;
@Value ("${stripe.api.base-url}")
    private String stripeApiBaseUrl;

    public ResponseEntity<String> createPayment() {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(stripeApiKey);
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

        ResponseEntity<String> response = restClient.method(HttpMethod.POST)
                .uri(stripeApiBaseUrl)
                .headers(httpHeaders -> {
                    httpHeaders.addAll(headers);
                })
                .body(formData)
                .retrieve()
                .toEntity(String.class);

        return response;
    }
}
