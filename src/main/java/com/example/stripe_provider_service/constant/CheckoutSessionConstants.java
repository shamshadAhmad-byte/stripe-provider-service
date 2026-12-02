package com.example.stripe_provider_service.constant;

public final class CheckoutSessionConstants {

    public static final String MODE_FIELD = "mode";
    public static final String SUCCESS_URL_FIELD = "success_url";
    public static final String LINE_ITEM_CURRENCY_FIELD = "line_items[%d][price_data][currency]";
    public static final String LINE_ITEM_PRODUCT_NAME_FIELD =
            "line_items[%d][price_data][product_data][name]";
    public static final String LINE_ITEM_AMOUNT_FIELD = "line_items[%d][price_data][unit_amount]";
    public static final String LINE_ITEM_QUANTITY_FIELD = "line_items[%d][quantity]";
    public static final String CURRENCY = "eur";

    private CheckoutSessionConstants() {
    }
}
