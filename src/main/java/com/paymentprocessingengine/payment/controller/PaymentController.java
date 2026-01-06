package com.paymentprocessingengine.payment.controller;

import com.paymentprocessingengine.payment.common.dto.AuthorizationRequest;
import com.paymentprocessingengine.payment.common.dto.CaptureRequest;
import com.paymentprocessingengine.payment.common.dto.RefundRequest;
import com.paymentprocessingengine.payment.common.dto.VoidAuthorizationRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {
    @PostMapping("/authorize")
    public ResponseEntity<?> authorizePayment(@RequestBody AuthorizationRequest request) {
    }

    @PostMapping("/capture")
    public ResponseEntity<?> capturePayment(@RequestBody CaptureRequest request) {
    }

    @PostMapping("/void")
    public ResponseEntity<?> voidPaymentAuthorization(@RequestBody VoidAuthorizationRequest request) {
    }

    @PostMapping("/refund")
    public ResponseEntity<?> refundPayment(@RequestBody RefundRequest request) {
    }

    @GetMapping("/history/{customerId}")
    public ResponseEntity<?> getPaymentHistory(@PathVariable String customerId) {
    }
}
