package com.paymentprocessingengine.payment.entity;

import com.paymentprocessingengine.payment.enums.PaymentState;
import jakarta.persistence.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class PaymentReceipt {
    private String referenceId;
    private String orderId;
    private String customerId;
    private String bankReferenceId;
    private String currency;
    private BigDecimal amount;
    private PaymentState paymentState;
    private LocalDateTime timestamp;
}
