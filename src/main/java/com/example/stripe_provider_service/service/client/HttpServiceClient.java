package com.example.stripe_provider_service.service.client;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestClient;

import com.example.stripe_provider_service.constant.ErrorCodeEnum;
import com.example.stripe_provider_service.dto.HttpRequest;
import com.example.stripe_provider_service.exception.StripeProviderException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@RequiredArgsConstructor
@Slf4j
public class HttpServiceClient {
    private final RestClient restClient;

    public ResponseEntity<String> createPayment(HttpRequest httpRequest) {
        try{
            ResponseEntity<String> response = restClient.method(httpRequest.getMethod())
                .uri(httpRequest.getUrl())
                .headers(httpHeaders -> {
                    httpHeaders.addAll(httpRequest.getHeaders());
                })
                .body(httpRequest.getBody())
                .retrieve()
                .toEntity(String.class);

            return response;
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            log.error("HTTPServiceEngine: http client error occured (4xx or 5xx) while making the HTTP request: {}", e.getMessage(), e);
            // print the exception response body
            log.error("Response body: {}", e.getResponseBodyAsString());
            // write code i wnat to send exception in ResponseEntity status,exception body and headers
            return new ResponseEntity<>(e.getResponseBodyAsString(), e.getResponseHeaders(), e.getStatusCode());
        } catch (Exception e) {
            log.error("Unexpected error occurred: {}", e.getMessage(), e);
            ErrorCodeEnum error = ErrorCodeEnum.STRIPE_PROVIDER_ERROR;
            throw new StripeProviderException(error.getErrorCode(), error.getErrorMessage(), e);
        }
    }
}