package com.paymentprocessingengine.payment.common.dto;

public record RefundRequest(
        String customerId,
        String authorizationId
) {
}
