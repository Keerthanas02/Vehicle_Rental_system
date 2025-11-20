package com.carrental.strategy;
import com.carrental.model.Vehicle;

public class DistancePricing implements PricingStrategy {
    public double calculatePrice(Vehicle vehicle, double kms) {
        // simple example: price * (kms / 10)
        return vehicle.getPrice() * (kms / 10.0);
    }
}
