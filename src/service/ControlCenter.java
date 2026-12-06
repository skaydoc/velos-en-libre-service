package service;

import model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * Central control system managing all stations and vehicle redistribution.
 * Implemented as a Singleton.
 */
public class ControlCenter {
    private static ControlCenter instance;
    private final List<Station> stations;
    private final List<Vehicle> allVehicles;
    private final Map<Vehicle, Long> theftCounters;
    private RedistributionStrategy redistributionStrategy;

    private ControlCenter() {
        this.stations = new ArrayList<>();
        this.allVehicles = new ArrayList<>();
        this.theftCounters = new HashMap<>();
        this.redistributionStrategy = new RoundRobinStrategy();
    }

    public static synchronized ControlCenter getInstance() {
        if (instance == null) {
            instance = new ControlCenter();
        }
        return instance;
    }

    public void registerStation(Station station) {
        stations.add(station);
    }

    public void registerVehicle(Vehicle vehicle) {
        allVehicles.add(vehicle);
        theftCounters.put(vehicle, 0L);
    }

    public void setRedistributionStrategy(RedistributionStrategy strategy) {
        this.redistributionStrategy = strategy;
    }

    public List<Station> getStations() {
        return new ArrayList<>(stations);
    }

    public List<Vehicle> getAllVehicles() {
        return new ArrayList<>(allVehicles);
    }

    public void checkAndRedistribute() {
        boolean needsRedistribution = stations.stream().anyMatch(Station::isCritical);
        
        if (needsRedistribution) {
            List<Vehicle> availableVehicles = allVehicles.stream()
                .filter(v -> v.getState() == VehicleState.AVAILABLE)
                .toList();
            
            if (!availableVehicles.isEmpty()) {
                redistributionStrategy.redistribute(stations, (List<Vehicle>) availableVehicles);
            }
        }
    }

    public void checkForTheft(long timeInterval) {
        for (Station station : stations) {
            for (Vehicle vehicle : station.getVehicles()) {
                if (vehicle.getState() == VehicleState.AVAILABLE) {
                    long counter = theftCounters.getOrDefault(vehicle, 0L);
                    theftCounters.put(vehicle, counter + timeInterval);
                    
                    if (theftCounters.get(vehicle) >= 2) {
                        vehicle.setState(VehicleState.STOLEN);
                        station.removeVehicle(vehicle);
                        theftCounters.remove(vehicle);
                    }
                } else {
                    theftCounters.put(vehicle, 0L);
                }
            }
        }
    }

    public void simulateTimeInterval() {
        for (Station station : stations) {
            if (station.getVehicles().isEmpty()) {
                station.incrementEmptyCounter();
            } else if (station.getAvailableSlots() == 0) {
                station.incrementFullCounter();
            }
        }
    }

    public void removeVehicle(Vehicle vehicle) {
        allVehicles.remove(vehicle);
        theftCounters.remove(vehicle);
    }
}
