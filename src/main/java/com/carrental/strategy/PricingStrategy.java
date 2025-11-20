package com.carrental.strategy;
import com.carrental.model.Vehicle;

public interface PricingStrategy {
    double calculatePrice(Vehicle vehicle, double value); // value: hours or kms
}
