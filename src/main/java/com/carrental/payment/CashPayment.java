package com.carrental.payment;

import com.carrental.util.LoggerUtil;
import java.util.logging.Logger;

public class CashPayment implements PaymentProcessor {
    private static final Logger logger = LoggerUtil.getLogger();
    public boolean processPayment(double amount) {
        logger.info("Paid " + amount + " in Cash (mock).");
        return true;
    }
}
