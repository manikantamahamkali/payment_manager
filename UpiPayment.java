package com.codespace.EasyBasket;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service("upiPayment")
public class UpiPayment implements PaymentServices {

    @Value("${payment.upi.provider}")
    private String provider;

    @Override
    public void pay() {
        System.out.println("Processing UPI Payment via " + provider);
    }
}