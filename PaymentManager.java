package com.codespace.EasyBasket;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class PaymentManager {

    private PaymentServices paymentService;

    // Default injection → UPI (because of @Primary)
    @Autowired
    public PaymentManager(PaymentServices paymentService) {
        this.paymentService = paymentService;
    }

    public void defaultPayment() {
        System.out.println("Default Payment:");
        paymentService.pay();
    }

    // Specific payment using Qualifier
    @Autowired
    @Qualifier("netBanking")
    private PaymentServices netBankingService;

    public void netBankingPayment() {
        System.out.println("Net Banking Payment:");
        netBankingService.pay();
    }
}