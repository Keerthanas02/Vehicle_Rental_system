package com.carrental.payment;

import com.carrental.util.LoggerUtil;
import java.util.logging.Logger;

public class UPIPayment implements PaymentProcessor {
    private static final Logger logger = LoggerUtil.getLogger();
    public boolean processPayment(double amount) {
        // dummy implementation
        logger.info("Paid " + amount + " via UPI (mock).");
        return true;
    }
}
