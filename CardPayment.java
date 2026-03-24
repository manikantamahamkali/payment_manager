package com.codespace.EasyBasket;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service("cardPayment")
public class CardPayment implements PaymentServices {

    @Value("${payment.card.type}")
    private String cardType;

    @Override
    public void pay() {
        System.out.println("Processing Card Payment using " + cardType);
    }
}