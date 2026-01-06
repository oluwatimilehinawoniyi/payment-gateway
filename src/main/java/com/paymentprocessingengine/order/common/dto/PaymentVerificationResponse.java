package com.paymentprocessingengine.order.common.dto;

public record PaymentVerificationResponse(
        String paymentId,
        boolean paid
) {
}
