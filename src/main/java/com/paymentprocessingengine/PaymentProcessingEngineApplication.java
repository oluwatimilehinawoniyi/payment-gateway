package com.paymentprocessingengine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class PaymentProcessingEngineApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentProcessingEngineApplication.class, args);
    }

}
