package exception;

/**
 * Base exception for bike-sharing system operations.
 */
public class BikeException extends Exception {
    public BikeException(String message) {
        super(message);
    }

    public BikeException(String message, Throwable cause) {
        super(message, cause);
    }
}
