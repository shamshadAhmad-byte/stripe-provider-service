package com.example.stripe_provider_service.exception;

import lombok.Getter;

@Getter
public class StripeProviderException extends RuntimeException {

    private final String errorCode;
    private final String errorMessage;

    public StripeProviderException(String errorCode, String errorMessage, Throwable cause) {
        super(errorMessage, cause);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }
}
