package exception;

/**
 * Exception thrown when a vehicle is not available for borrowing.
 */
public class VehicleNotAvailableException extends BikeException {
    public VehicleNotAvailableException(String vehicleId) {
        super("Vehicle " + vehicleId + " is not available for borrowing");
    }
}
