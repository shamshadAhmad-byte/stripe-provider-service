package com.example.stripe_provider_service.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.stripe.model.Event;
import com.stripe.model.checkout.Session;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProcessService {

    @Async
    public void process(Event event) {
        log.info("Processing...");

        log.info("Validated Stripe webhook event: type={}, id={}", event.getType(), event.getId());
        if ("checkout.session.completed".equals(event.getType())
                || "checkout.session.async_payment_succeeded".equals(event.getType())) {
            log.info("Checkout session completed or async payment succeeded event received.");
            if (event.getDataObjectDeserializer().getObject().orElse(null) instanceof Session session) {
                if ("paid".equals(session.getPaymentStatus())) {
                    log.info("Payment is paid.");
                } else {
                    log.info("Payment is not paid. Payment status={}", session.getPaymentStatus());
                }
            } else {
                log.warn("Could not deserialize checkout session from event.");
            }
        }

    }

}
