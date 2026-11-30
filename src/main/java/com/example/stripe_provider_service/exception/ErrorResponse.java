package com.example.stripe_provider_service.exception;

import lombok.Data;

@Data
public class ErrorResponse {

    private final String errorCode;
    private final String errorMessage;
    private final int statusCode;
}
