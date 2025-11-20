package com.carrental.strategy;
import com.carrental.model.Vehicle;
import java.util.Comparator;
import java.util.List;

public class LeastBookedStrategy implements VehicleSelectionStrategy {
    public Vehicle select(List<Vehicle> vehicles) {
        return vehicles.stream().min(Comparator.comparingInt(Vehicle::getBookingCount)).orElse(null);
    }
}
