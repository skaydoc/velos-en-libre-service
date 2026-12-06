package model;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a bike station where vehicles can be deposited and withdrawn.
 */
public class Station {
    private final String id;
    private final int capacity;
    private final List<Vehicle> vehicles;
    private int emptyCounter;
    private int fullCounter;

    public Station(String id, int capacity) {
        if (capacity < 10 || capacity > 20) {
            throw new IllegalArgumentException("Station capacity must be between 10 and 20");
        }
        this.id = id;
        this.capacity = capacity;
        this.vehicles = new ArrayList<>();
        this.emptyCounter = 0;
        this.fullCounter = 0;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAvailableSlots() {
        return capacity - vehicles.size();
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> available = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getState() == VehicleState.AVAILABLE) {
                available.add(v);
            }
        }
        return available;
    }

    public boolean addVehicle(Vehicle vehicle) {
        if (getAvailableSlots() > 0) {
            vehicles.add(vehicle);
            vehicle.setState(VehicleState.AVAILABLE);
            resetCounters();
            return true;
        }
        return false;
    }

    public boolean removeVehicle(Vehicle vehicle) {
        if (vehicles.remove(vehicle)) {
            resetCounters();
            return true;
        }
        return false;
    }

    public void incrementEmptyCounter() {
        this.emptyCounter++;
    }

    public void incrementFullCounter() {
        this.fullCounter++;
    }

    public int getEmptyCounter() {
        return emptyCounter;
    }

    public int getFullCounter() {
        return fullCounter;
    }

    public void resetCounters() {
        this.emptyCounter = 0;
        this.fullCounter = 0;
    }

    public boolean isCritical() {
        return emptyCounter >= 2 || fullCounter >= 2;
    }

    @Override
    public String toString() {
        return "Station{" + "id='" + id + '\'' + ", capacity=" + capacity 
               + ", vehicles=" + vehicles.size() + '}';
    }
}
