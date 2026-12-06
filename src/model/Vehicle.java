package model;
/**
 * Abstract base class representing a vehicle in the bike-sharing system.
 */
public abstract class Vehicle {
    protected final String id;
    protected VehicleState state;
    protected int usageCounter;
    protected static final int MAINTENANCE_THRESHOLD = 10;
    protected double costPerHour;

    public Vehicle(String id, double costPerHour) {
        this.id = id;
        this.costPerHour = costPerHour;
        this.state = VehicleState.AVAILABLE;
        this.usageCounter = 0;
    }

    public String getId() {
        return id;
    }

    public VehicleState getState() {
        return state;
    }

    public void setState(VehicleState state) {
        this.state = state;
    }

    public double getCostPerHour() {
        return costPerHour;
    }

    public void incrementUsage() {
        this.usageCounter++;
    }

    public int getUsageCounter() {
        return usageCounter;
    }

    public boolean requiresMaintenance() {
        return usageCounter >= MAINTENANCE_THRESHOLD;
    }

    public void resetUsageCounter() {
        this.usageCounter = 0;
    }

    @Override
    public String toString() {
        return "Vehicle{" + "id='" + id + '\'' + ", state=" + state + '}';
    }
}
