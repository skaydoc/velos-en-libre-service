package service;

import model.*;
import java.util.List;

/**
 * Round-robin redistribution strategy: fills critical stations sequentially.
 */
public class RoundRobinStrategy implements RedistributionStrategy {
    @Override
    public void redistribute(List<Station> stations, List<Vehicle> availableVehicles) {
        int vehicleIndex = 0;
        
        for (Station station : stations) {
            if (station.isCritical() && vehicleIndex < availableVehicles.size()) {
                while (station.getAvailableSlots() > 0 && vehicleIndex < availableVehicles.size()) {
                    Vehicle vehicle = availableVehicles.get(vehicleIndex++);
                    if (vehicle.getState() == VehicleState.AVAILABLE) {
                        station.addVehicle(vehicle);
                    }
                }
                station.resetCounters();
            }
        }
    }
}
