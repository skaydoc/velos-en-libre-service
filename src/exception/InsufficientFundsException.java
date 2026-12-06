package exception;

/**
 * Exception thrown when a user has insufficient balance to borrow a vehicle.
 */
public class InsufficientFundsException extends BikeException {
    public InsufficientFundsException(String userId, double required, double available) {
        super(String.format("User %s has insufficient funds. Required: %.2f, Available: %.2f", 
              userId, required, available));
    }
}
