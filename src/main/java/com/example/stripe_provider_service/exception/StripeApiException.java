package com.example.stripe_provider_service.exception;

import lombok.Getter;

@Getter
public class StripeApiException extends RuntimeException {

    private final String responseBody;
    private final String errorCode;
    private final int statusCode;

    public StripeApiException(String errorCode, String stripeError, int statusCode) {
        super("Stripe returned an error response");
        this.responseBody = stripeError.toString();
        this.errorCode = errorCode;
        this.statusCode = statusCode;
    }
}
