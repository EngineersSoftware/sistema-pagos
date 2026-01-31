package com.paypro.strategy;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.andresh.devsenior.exception.PaymentException;
import com.andresh.devsenior.model.PaymentRequest;
import com.andresh.devsenior.strategy.CreditCardProcessor;

class CreditCardProcessorTest {

    private CreditCardProcessor creditCardProcessor;

    @BeforeEach
    void setUp(){
        creditCardProcessor = new CreditCardProcessor();
    }

    @Test
    void shouldProcessPaymentWhenAmountIsWithinLimit() {
        PaymentRequest request = new PaymentRequest("TXN-1", 100.00, "USD");
        assertDoesNotThrow(() -> creditCardProcessor.process(request));
    }

    @Test
    void shoulThrowExceptionWhenAmountExceedsLimit() {
        PaymentRequest request = new PaymentRequest("TXN-2", 9999.00, "USD");
        PaymentException exception = assertThrows(PaymentException.class, () -> {
            creditCardProcessor.process(request);
        });
        assertEquals("Limite de credito excedido", exception.getMessage());
    }

}
