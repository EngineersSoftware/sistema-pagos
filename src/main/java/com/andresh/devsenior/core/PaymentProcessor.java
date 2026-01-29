package com.andresh.devsenior.core;

import com.andresh.devsenior.exception.PaymentException;
import com.andresh.devsenior.model.PaymentRequest;

public interface PaymentProcessor {
    void process(PaymentRequest request) throws PaymentException;
}
