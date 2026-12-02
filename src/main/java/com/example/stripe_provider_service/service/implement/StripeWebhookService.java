package com.example.stripe_provider_service.service.implement;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.example.stripe_provider_service.service.ProcessService;
import com.example.stripe_provider_service.service.interfaces.StripeWebhook;
import com.stripe.model.Event;
import com.stripe.net.Webhook;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@Slf4j
@RequiredArgsConstructor 
public class StripeWebhookService implements StripeWebhook {

    private final ProcessService processService;

     @Value("${stripe.api.webhook-secret}")
    private String endpointSecret;

    @Override
    public String stripeWebhook(String payload, String sigHeader) {
         log.info("Received Stripe webhook event at service layer");


        Event event = null;

        try {

            event = Webhook.constructEvent(payload, sigHeader, endpointSecret);

            processService.process(event);

        } catch (Exception e) {
            // Invalid payload
            log.error("Error processing Stripe webhook: {}", e.getMessage());
        }
        return "Webhook processed successfully";
    }
    
}
