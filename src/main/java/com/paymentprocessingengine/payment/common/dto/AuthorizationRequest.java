package com.paymentprocessingengine.payment.common.dto;

public record AuthorizationRequest(
        String amount,
        String cardNUmber,
        String cvv,
        int expiryMonth,
        int expiryYear,
        String orderId,
        String customerId
) {
}
