package com.example.stripe_provider_service.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

import lombok.Data;

@Data 
public class PaymentResDto {
    @JsonAlias("id")
    private String referenceId;
    private String url;
}
