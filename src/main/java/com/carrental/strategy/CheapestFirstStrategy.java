package com.carrental.strategy;
import com.carrental.model.Vehicle;
import java.util.Comparator;
import java.util.List;

public class CheapestFirstStrategy implements VehicleSelectionStrategy {
    public Vehicle select(List<Vehicle> vehicles) {
        return vehicles.stream().min(Comparator.comparingDouble(Vehicle::getPrice)).orElse(null);
    }
}
