package com.example.stripe_provider_service.service.helper;

import java.util.Locale;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import com.example.stripe_provider_service.constant.CheckoutSessionConstants;
import com.example.stripe_provider_service.dto.HttpRequest;
import com.example.stripe_provider_service.dto.PaymentReqDto;

@Service 
public class CheckoutSessionHelper {

    public HttpRequest createHttpRequest(String stripeApiBaseUrl, PaymentReqDto paymentReqDto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();

        // Checkout mode
        formData.add(CheckoutSessionConstants.MODE_FIELD, paymentReqDto.getMode());

        // Success URL
        formData.add(
                CheckoutSessionConstants.SUCCESS_URL_FIELD,
                paymentReqDto.getSuccessUrl());

        for (int i = 0; i < paymentReqDto.getLineItems().size(); i++) {
            PaymentReqDto.LineItems lineItem = paymentReqDto.getLineItems().get(i);
            formData.add(
                    String.format(Locale.ROOT, CheckoutSessionConstants.LINE_ITEM_CURRENCY_FIELD, i),
                    CheckoutSessionConstants.CURRENCY);
            formData.add(
                    String.format(Locale.ROOT, CheckoutSessionConstants.LINE_ITEM_PRODUCT_NAME_FIELD, i),
                    lineItem.getProductName());
            formData.add(
                    String.format(Locale.ROOT, CheckoutSessionConstants.LINE_ITEM_AMOUNT_FIELD, i),
                    lineItem.getAmount());
            formData.add(
                    String.format(Locale.ROOT, CheckoutSessionConstants.LINE_ITEM_QUANTITY_FIELD, i),
                    String.valueOf(lineItem.getQuantity()));
        }

        HttpRequest httpRequest = new HttpRequest();
        httpRequest.setMethod(HttpMethod.POST);
        httpRequest.setUrl(stripeApiBaseUrl);
        httpRequest.setHeaders(headers);
        httpRequest.setBody(formData);
        return httpRequest;
    }
    
}
