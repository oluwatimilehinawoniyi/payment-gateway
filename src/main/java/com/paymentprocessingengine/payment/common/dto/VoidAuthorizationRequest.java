package com.paymentprocessingengine.payment.common.dto;

public record VoidAuthorizationRequest(
        String customerId,
        String authorizationId
) {
}
