package com.andresh.devsenior.factory;

import com.andresh.devsenior.core.PaymentProcessor;
import com.andresh.devsenior.strategy.CreditCardProcessor;
import com.andresh.devsenior.strategy.PayPalProcessor;

public class PaymentFactory {

    public static PaymentProcessor getProcessor (String type){
        return switch (type.toUpperCase()){
            case "CARD" -> new CreditCardProcessor();
            case "PAYPAL" -> new PayPalProcessor();
            default -> throw new IllegalArgumentException(" Metodo no soportado: " + type);
        };
    }

}
