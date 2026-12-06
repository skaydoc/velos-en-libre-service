package model;
/**
 * Enumeration representing different types of bikes.
 */
public enum BikeType {
    CLASSIC(5.0, "Classic bike"),
    ELECTRIC(10.0, "Electric bike"),
    FOLDING(7.0, "Folding bike");

    private final double baseCost;
    private final String description;

    BikeType(double baseCost, String description) {
        this.baseCost = baseCost;
        this.description = description;
    }

    public double getBaseCost() {
        return baseCost;
    }

    public String getDescription() {
        return description;
    }
}
