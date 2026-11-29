package com.example.stripe_provider_service.dto;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.util.MultiValueMap;

import lombok.Data;

@Data 
public class HttpRequest {
    private HttpMethod method;
    private String url;
    private MultiValueMap<String, String> body;
    private HttpHeaders headers;
}
