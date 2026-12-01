package com.example.stripe_provider_service.service.helper;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.stripe_provider_service.constant.ErrorCodeEnum;
import com.example.stripe_provider_service.dto.PaymentResDto;
import com.example.stripe_provider_service.exception.StripeApiException;
import com.example.stripe_provider_service.exception.ValidationException;
import com.example.stripe_provider_service.utils.JsonUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.JsonNode;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrepareHttpResponse {
    private final JsonUtil jsonUtil;

    public PaymentResDto prepareResponse(ResponseEntity<String> stripeResponse) {

        if (stripeResponse.getStatusCode().is4xxClientError() || stripeResponse.getStatusCode().is5xxServerError()) {
            String responseBody = stripeResponse.getBody();
            log.error("Stripe response error body: {}", responseBody);
            String stripeError = jsonUtil.formatStripeError(responseBody);
            throw new StripeApiException("30001", stripeError, stripeResponse.getStatusCode().value());
        }
        String responseBody = stripeResponse.getBody();
        log.info("Stripe response body: {}", responseBody);
        PaymentResDto paymentResDto = jsonUtil.convertJsonToObject(responseBody, PaymentResDto.class);
        if (paymentResDto.getReferenceId() == null || paymentResDto.getReferenceId().isEmpty()
                || paymentResDto.getReferenceId().isBlank()
                || paymentResDto.getUrl() == null || paymentResDto.getUrl().isEmpty()
                || paymentResDto.getUrl().isBlank()) {
            log.error("Stripe response does not contain referenceId: {}", responseBody);
            throw new ValidationException(ErrorCodeEnum.STRIPE_PROVIDER_ERROR.getErrorCode(),
                    ErrorCodeEnum.STRIPE_PROVIDER_ERROR.getErrorMessage(), stripeResponse.getStatusCode().value());
        }
        log.info("Stripe response converted to PaymentResDto: {}", paymentResDto);
        return paymentResDto;

    }

}
