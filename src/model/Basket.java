package model;

/**
 * Represents a basket accessory for bikes.
 */
public class Basket implements Accessory {
    private static final double COST = 2.0;

    @Override
    public String getName() {
        return "Basket";
    }

    @Override
    public double getAdditionalCost() {
        return COST;
    }

    @Override
    public String toString() {
        return "Basket{cost=" + COST + '}';
    }
}
