package com.paymentprocessingengine.order.controller;

import com.paymentprocessingengine.order.common.dto.PaymentStatusResponse;
import com.paymentprocessingengine.order.common.dto.PaymentVerificationResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @GetMapping("/{orderId}/payment/status")
    public PaymentStatusResponse getPaymentStatus(
            @PathVariable String orderId
    ) {
    }

    @GetMapping("/{orderId}/payment/verify")
    public PaymentVerificationResponse verifyPayment(
            @PathVariable Long orderId
    ) {
    }
}
