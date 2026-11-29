package com.example.stripe_provider_service.service.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.stripe_provider_service.dto.HttpRequest;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor
public class HttpServiceClient {
    private final RestClient restClient;

    public ResponseEntity<String> createPayment(HttpRequest httpRequest) {

        ResponseEntity<String> response = restClient.method(httpRequest.getMethod())
                .uri(httpRequest.getUrl())
                .headers(httpHeaders -> {
                    httpHeaders.addAll(httpRequest.getHeaders());
                })
                .body(httpRequest.getBody())
                .retrieve()
                .toEntity(String.class);

        return response;
    }
}
