package model;

/**
 * Represents a baggage rack accessory for bikes.
 */
public class BaggageRack implements Accessory {
    private static final double COST = 3.0;

    @Override
    public String getName() {
        return "Baggage Rack";
    }

    @Override
    public double getAdditionalCost() {
        return COST;
    }

    @Override
    public String toString() {
        return "BaggageRack{cost=" + COST + '}';
    }
}
