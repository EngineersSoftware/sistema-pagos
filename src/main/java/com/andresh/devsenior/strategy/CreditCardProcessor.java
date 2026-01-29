package com.andresh.devsenior.strategy;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.andresh.devsenior.core.PaymentProcessor;
import com.andresh.devsenior.exception.PaymentException;
import com.andresh.devsenior.model.PaymentRequest;

public class CreditCardProcessor implements PaymentProcessor {

    private static final Logger LOG = LoggerFactory.getLogger(CreditCardProcessor.class);

    @Override
    public void process(PaymentRequest request) throws PaymentException {
        LOG.info("Procesando tarjeta de credito para la transaccion: {}", request.transactionId());
        // Simulacion: si el monto es mayor a 5000, lanzamos error de fondo.
        if (request.amount() > 5000) {
            LOG.warn("Fondos insuficientes para el monto: {}", request.amount());
            throw new PaymentException("Limite de credito excedido..");
        }
        LOG.info("Pago de {} {} autorizado exitosamente.", request.amount(), request.currency());
    }
}