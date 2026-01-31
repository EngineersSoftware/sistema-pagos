package com.paypro.factory;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.andresh.devsenior.core.PaymentProcessor;
import com.andresh.devsenior.factory.PaymentFactory;
import com.andresh.devsenior.strategy.CreditCardProcessor;

class PaymentFactoryTest {

    @Test
    @DisplayName("Debe retornar CreditCardProcessor cuando el tipo es CARD")
    void shouldReturnCreditCardProcessor(){
        PaymentProcessor processor = PaymentFactory.getProcessor("CARD");
        assertNotNull(processor);
        assertTrue(processor instanceof CreditCardProcessor);
    }

    @Test
    @DisplayName("Debe lanzar IllegalArgumentException para metodo no soportados")
    void shouldThwroExceptionForInvalidMethod(){
        assertThrows(IllegalArgumentException.class, () -> {
            PaymentFactory.getProcessor("BITCOIN");
        }
    );
    }

}
