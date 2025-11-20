package com.carrental.strategy;
import com.carrental.model.Vehicle;
import java.util.List;

public interface VehicleSelectionStrategy {
    Vehicle select(List<Vehicle> vehicles);
}
