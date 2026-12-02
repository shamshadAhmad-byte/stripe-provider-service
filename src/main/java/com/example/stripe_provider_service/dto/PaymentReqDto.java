package com.example.stripe_provider_service.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data 
@ToString
public class PaymentReqDto {
    private String mode;
    private String successUrl;
    private List<LineItems> lineItems;

@Data
    @NoArgsConstructor
    @AllArgsConstructor
@ToString
public static class LineItems {
    private String price;
    private Integer quantity;
    private String productName;
    private String amount;
}

}


