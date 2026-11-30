package com.example.stripe_provider_service.service.helper;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.stripe_provider_service.constant.ErrorCodeEnum;
import com.example.stripe_provider_service.dto.PaymentResDto;
import com.example.stripe_provider_service.exception.ValidationException;
import com.example.stripe_provider_service.utils.JsonUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PrepareHttpResponse {
    private final JsonUtil jsonUtil;

    public PrepareHttpResponse(JsonUtil jsonUtil) {
        this.jsonUtil = jsonUtil;
    }

    public PaymentResDto prepareResponse(ResponseEntity<String> stripeResponse) {

        if (stripeResponse.getStatusCode().is2xxSuccessful()) {
            String responseBody = stripeResponse.getBody();
            log.info("Stripe response body: {}", responseBody);
            PaymentResDto paymentResDto = jsonUtil.convertJsonToObject(responseBody, PaymentResDto.class);
            log.info("Stripe response converted to PaymentResDto: {}", paymentResDto);
            return paymentResDto;
        }
        
        log.error("Stripe response error: {}", stripeResponse.getBody());
        throw new ValidationException(ErrorCodeEnum.STRIPE_API_ERROR.getErrorCode(), ErrorCodeEnum.STRIPE_API_ERROR.getErrorMessage(), stripeResponse.getStatusCode().value());
       
    }

}
