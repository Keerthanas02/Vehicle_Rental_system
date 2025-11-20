package com.carrental.service;

import com.carrental.dao.VehicleDAO;
import com.carrental.dao.BookingDAO;
import com.carrental.model.Vehicle;
import com.carrental.model.Booking;
import com.carrental.payment.PaymentProcessor;
import com.carrental.strategy.PricingStrategy;
import com.carrental.strategy.VehicleSelectionStrategy;
import com.carrental.util.LoggerUtil;

import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

public class BookingService {
    private static final Logger logger = LoggerUtil.getLogger();
    private final VehicleDAO vehicleDAO = new VehicleDAO();
    private final BookingDAO bookingDAO = new BookingDAO();

    public Vehicle selectVehicle(List<Vehicle> candidates, VehicleSelectionStrategy strategy) {
        return strategy.select(candidates);
    }

    public double calculatePrice(Vehicle v, PricingStrategy pricingStrategy, double value) {
        return pricingStrategy.calculatePrice(v, value);
    }

    public boolean bookVehicle(int vehicleId, String customerName, LocalDate start, LocalDate end,
                               double amount, PaymentProcessor payment) {
        // 1. try transactional rent
        boolean rented = vehicleDAO.rentVehicleTransactional(vehicleId);
        if (!rented) {
            logger.warning("Vehicle could not be rented (not available): " + vehicleId);
            return false;
        }
        // 2. process payment
        boolean paid = payment.processPayment(amount);
        if (!paid) {
            logger.warning("Payment failed. Rolling back not implemented in mock.");
            return false;
        }
        // 3. insert booking
        Booking b = new Booking(vehicleId, customerName, start, end, amount);
        boolean ok = bookingDAO.insertBooking(b);
        if (ok) logger.info("Booking completed for vehicle " + vehicleId);
        return ok;
    }
}
