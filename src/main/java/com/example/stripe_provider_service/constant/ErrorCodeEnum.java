package com.example.stripe_provider_service.constant;

import lombok.Getter;

@Getter 
public enum ErrorCodeEnum {

    INTERNAL_SERVER_ERROR("30000", "An unexpected error occurred"),
    INVALID_REQUEST("30002", "Payment request must not be null"),
    APPLICATION_CONTEXT_NOT_INITIALIZED("30003", "Application context is not initialized"),
    INVALID_JSON_FORMAT("30004", "Invalid JSON format"),
    HMAC_GENERATION_FAILED("30005", "Unable to generate HMAC-SHA256 signature"),
    INVALID_STRIPE_RESPONSE("30006", "Stripe returned an invalid checkout session response"),
    STRIPE_API_ERROR("30007", "Error occurred while calling Stripe API"),
    STRIPE_PROVIDER_ERROR("30008", "An error occurred while processing the Stripe provider request");
    private final String errorCode;
    private final String errorMessage;

    ErrorCodeEnum(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }
}
