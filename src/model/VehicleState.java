package model;
/**
 * Enumeration representing the possible states of a vehicle.
 */
public enum VehicleState {
    AVAILABLE("Available for borrowing"),
    BORROWED("Currently borrowed"),
    IN_MAINTENANCE("Under maintenance"),
    STOLEN("Vehicle has been stolen");

    private final String description;

    VehicleState(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
