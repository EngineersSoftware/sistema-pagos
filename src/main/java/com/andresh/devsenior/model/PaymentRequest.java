package com.andresh.devsenior.model;

/**
 * Usamos record para asegurar inmutabilidad de los datos del pago.
 */
public record PaymentRequest( String transactionId, double amount, String currency ) {}