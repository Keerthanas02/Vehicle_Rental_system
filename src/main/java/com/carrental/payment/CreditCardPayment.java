package com.carrental.payment;

import com.carrental.util.LoggerUtil;
import java.util.logging.Logger;

public class CreditCardPayment implements PaymentProcessor {
    private static final Logger logger = LoggerUtil.getLogger();
    public boolean processPayment(double amount) {
        logger.info("Paid " + amount + " via Credit Card (mock).");
        return true;
    }
}
