package com.carrental.strategy;
import com.carrental.model.Vehicle;

public class HourlyPricing implements PricingStrategy {
    public double calculatePrice(Vehicle vehicle, double hours) {

        return vehicle.getPrice() * hours;
    }
}
