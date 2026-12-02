package com.example.stripe_provider_service.service.interfaces;

public interface StripeWebhook {

    String stripeWebhook(String payload, String sigHeader);
    
}
