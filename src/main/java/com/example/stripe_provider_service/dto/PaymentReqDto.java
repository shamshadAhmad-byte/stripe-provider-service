package com.example.stripe_provider_service.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
@Getter 
@Setter 
@ToString
public class PaymentReqDto {
    private String mode;
    private String successUrl;
    private List<LineItemRequest> lineItems;

}

@Getter 
@Setter 
@ToString
class LineItemRequest {
    private String price;
    private int quantity;
    private String productName;
    private String amount;
}
