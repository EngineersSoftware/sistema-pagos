package com.andresh.devsenior.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.andresh.devsenior.core.PaymentProcessor;
import com.andresh.devsenior.exception.GatewayTimeoutException;
import com.andresh.devsenior.model.PaymentRequest;

public class PayPalProcessor implements PaymentProcessor {

    private static final Logger LOG = LoggerFactory.getLogger(PayPalProcessor.class);


    @Override
    public void process(PaymentRequest request) throws GatewayTimeoutException {
       LOG.info("[PayPal] Iniciando sesion para el usuario vinculado a la transaccion {}", request.transactionId());

       // Simulamos una latencia o fallo de red
       boolean networkError = Math.random() > 0.0; // 20% de probabilidad de fallo

       if (networkError) {
        LOG.error("[PayPal] El servidor de pagos no respondio a tiempo");
        throw new GatewayTimeoutException("Tiempo de espera agotado en el gateway de PayPal");
       }

       LOG.info("[PayPal] Pago de {} {} procesado con exito.", request.amount(), request.currency());
    }


    
}
