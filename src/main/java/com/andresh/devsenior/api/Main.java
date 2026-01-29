package com.andresh.devsenior.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.andresh.devsenior.core.PaymentProcessor;
import com.andresh.devsenior.exception.PaymentException;
import com.andresh.devsenior.factory.PaymentFactory;
import com.andresh.devsenior.model.PaymentRequest;

public class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        LOG.info("########## SISTEMA DE PAGOS INICIADO ########");

        try {
            // 1. Crear el DTO
            PaymentRequest pedido = new PaymentRequest("TXN-9888", 4000.0, "USD");

            // 2. Obtener el procesador mediante factory
            PaymentProcessor processor = PaymentFactory.getProcessor("CARD");

            // 3. Ejecutar el proceso
            processor.process(pedido);
        } catch (PaymentException e) {
            LOG.error("[ERROR DE NEGOCIO] No se pudo completar el pago: {}", e.getMessage());
        } catch (Exception e) {
            LOG.error("[ERROR CRITICO] Fallo inesperado en el sistema", e.getMessage());
        } finally {
            LOG.info(" ##### FIN DEL PROCESO DE PAGO ####");
        }
    }

}
