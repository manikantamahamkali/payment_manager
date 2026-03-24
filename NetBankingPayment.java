package com.codespace.EasyBasket;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service("netBanking")
public class NetBankingPayment implements PaymentServices {

    @Value("${payment.netbanking.bank}")
    private String bank;

    @Override
    public void pay() {
        System.out.println("Processing Net Banking via " + bank);
    }
}