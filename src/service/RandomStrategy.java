package service;
import model.*;

import java.util.List;
import java.util.Random;

/**
 * Random redistribution strategy: distributes vehicles randomly to critical stations.
 */
public class RandomStrategy implements RedistributionStrategy {
    private final Random random = new Random();

    @Override
    public void redistribute(List<Station> stations, List<Vehicle> availableVehicles) {
        for (Vehicle vehicle : availableVehicles) {
            if (vehicle.getState() == VehicleState.AVAILABLE) {
                Station randomStation = getRandomCriticalStation(stations);
                if (randomStation != null && randomStation.getAvailableSlots() > 0) {
                    randomStation.addVehicle(vehicle);
                    randomStation.resetCounters();
                }
            }
        }
    }

    private Station getRandomCriticalStation(List<Station> stations) {
        List<Station> criticalStations = stations.stream()
            .filter(Station::isCritical)
            .toList();
        
        if (criticalStations.isEmpty()) {
            return null;
        }
        
        return criticalStations.get(random.nextInt(criticalStations.size()));
    }
}
