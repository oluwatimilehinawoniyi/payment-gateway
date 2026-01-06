package com.paymentprocessingengine.payment.common.dto;

public record CaptureRequest(
        String customerId,
        String authorizationId,
        String amount
) {
}
